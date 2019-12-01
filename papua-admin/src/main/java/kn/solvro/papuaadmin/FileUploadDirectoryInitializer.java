package kn.solvro.papuaadmin;

import kn.solvro.papuaadmin.domain.FileStorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class FileUploadDirectoryInitializer implements CommandLineRunner {

    private final FileStorageService fileStorageService;

    @Override
    public void run(String... args) throws Exception {
        fileStorageService.deleteAll();
        fileStorageService.init();
        log.debug("Directory for storing files initialized!");
    }
}
