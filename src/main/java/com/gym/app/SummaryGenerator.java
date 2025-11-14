package com.gym.app;

import com.gym.app.entity.Trainer;
import com.gym.app.entity.Workload;
import com.gym.app.repository.TrainerRepository;
import com.gym.app.utils.S3Uploader;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SummaryGenerator {
    private static final String BASE_DIRECTORY = "/tmp/summaries";

    private static final String BASE_FILE_NAME = "Trainers_Trainings_summary_";

    public static final String COLUMNS = "firstName,lastName,totalHours";

    private final String S3_BUCKET_NAME = "your-bucket-name";

    private final String S3_PREFIX = "your-prefix";

    private static final String TARGET_FILE_EXTENSION = ".csv";

    private TrainerRepository trainerRepository;

    private S3Uploader s3Uploader;

    public SummaryGenerator(TrainerRepository trainerRepository, S3Uploader s3Uploader) {
        this.trainerRepository = trainerRepository;
        this.s3Uploader = s3Uploader;
    }

    public SummaryGenerator() {
        this.trainerRepository = new TrainerRepository();
        this.s3Uploader = new S3Uploader();
    }

    public void generateSummary() throws IOException {
        List<Trainer> trainers = trainerRepository.getTrainers();

        for (Trainer trainer: trainers) {
            String firstName = trainer.getFirstName();
            String lastName = trainer.getLastName();
            Map<String, List<Workload>> workloads = trainer.getWorkLoads();

            Set<String> keys = workloads.keySet();

            for (String year: keys) {
                List<Workload> list = workloads.get(year);

                for (Workload workload: list) {
                    writeToFile(workload, year, firstName, lastName);
                }
            }
        }

        s3Uploader.uploadAllFiles(S3_BUCKET_NAME, TARGET_FILE_EXTENSION, S3_PREFIX, Paths.get(BASE_DIRECTORY));
    }

    private void writeToFile(Workload workload, String year, String firstName, String lastName) throws IOException {
        FileWriter fileWriter = null;
        BufferedWriter bufferedWriter = null;

        try {
            Path path = Paths.get(BASE_DIRECTORY);

            if (!Files.isDirectory(path)) {
                Files.createDirectories(path);
            }

            int month = workload.getMonth();

            String fileDirectory = BASE_DIRECTORY + "/" + BASE_FILE_NAME + year + "_" + month + TARGET_FILE_EXTENSION;

            File file = new File(fileDirectory);

            if (!file.exists()) {
                file.createNewFile();
            }

            fileWriter = new FileWriter(file, true);
            bufferedWriter = new BufferedWriter(fileWriter);


            if (file.length() == 0) {
                bufferedWriter.write(COLUMNS);
            }

            bufferedWriter.newLine();
            bufferedWriter.write(firstName + ",");
            bufferedWriter.write(lastName + ",");
            bufferedWriter.write(workload.getTotalHours() + "");
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }

            if (fileWriter != null) {
                fileWriter.close();
            }
        }
    }
}
