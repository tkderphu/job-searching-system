package site.viosmash.service.user;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import site.viosmash.dal.dataobject.User;
import site.viosmash.dal.repository.UserRepository;
import site.viosmash.exception.ServiceException;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;
import java.util.concurrent.*;

@SpringBootTest
class UserServiceImplTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void insert1() throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for(int i = 410_000; i < 600_000; i++) {
                User user = new User()
                        .setEmail(String.format("quangphu%d@gmail.com", i))
                        .setPassword("test" + i)
                        .setUsername("test" + i)
                        .setLastName("nguyen " + i)
                        .setFirstName("phu " + i);
                this.userRepository.save(user);
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i = 600_000; i < 800_000; i++) {
                User user = new User()
                        .setEmail(String.format("quangphu%d@gmail.com", i))
                        .setPassword("test" + i)
                        .setUsername("test" + i)
                        .setLastName("nguyen " + i)
                        .setFirstName("phu " + i);
                this.userRepository.save(user);
            }
        });

        Thread t3 = new Thread(() -> {
            for(int i = 800_000; i < 1_000_000; i++) {
                User user = new User()
                        .setEmail(String.format("quangphu%d@gmail.com", i))
                        .setPassword("test" + i)
                        .setUsername("test" + i)
                        .setLastName("nguyen " + i)
                        .setFirstName("phu " + i);
                this.userRepository.save(user);
            }
        });
        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("completed batch insert");
    }

    @Test
    public void exportFileCsv() throws IOException, InterruptedException, ExecutionException {
        String fileName = UUID.randomUUID().toString();
        File file = new File(fileName + ".csv");
        if(!file.exists()) {
            file.createNewFile();
        }
        int totalTask = 8;
        int pageSize = 150_000;
        ExecutorService executor = Executors.newFixedThreadPool(totalTask);
        List<Future<Void>> futures = new ArrayList<>();
        Long begin = System.currentTimeMillis();

        for(int i = 0; i <totalTask; i++) {
            final int pageNumber = i;
            String taskName = "task-" + pageNumber;
            futures.add(executor.submit(() -> {
                try {
                    Long init = System.currentTimeMillis();
                    List<User> users = this.userRepository
                            .findAll(PageRequest.of(pageNumber, pageSize))
                            .getContent();
                    FileWriter fis = new FileWriter(file, true);
                    for(int j = 0; j < users.size(); j++) {
                        fis.write(users.get(j).getCsvFormat());
                    }
                    Long end = System.currentTimeMillis();

                    Double time =  (((end - init) * 1.0)/1000);
                    System.out.println(String.format("Completed time for task: %s is: %s", taskName, time));
                    return null;
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }));
        }

        for(Future future : futures) {
            future.get();
        }
        Long end = System.currentTimeMillis();
        Double time =  (((end - begin) * 1.0)/1000);


        System.out.println("Completed all task: " + time);
    }

    @Test
    public void exportFileCsv2() throws IOException, InterruptedException {
        String fileName = UUID.randomUUID().toString();
        File file = new File(fileName + ".csv");
        if(!file.exists()) {
            file.createNewFile();
        }

        Long init = System.currentTimeMillis();
        List<User> users = this.userRepository
                .findAll();
        FileWriter fis = new FileWriter(file, true);
        for(int i = 0; i < users.size(); i++) {
            if(users.get(i).getId().equals(900000l)) {
                System.out.println("900_000");
            }
            fis.write(users.get(i).getCsvFormat());
        }
        Long end = System.currentTimeMillis();

        Double time =  (((end - init) * 1.0)/1000);
        System.out.println(String.format("Completed time for task: " + time));
        System.out.println("Completed all task");
    }

    private CompletableFuture<Void> writeUserToFile(String taskName,
                                                    int page,
                                                    int limit,
                                                    File file) throws IOException {
        return CompletableFuture.runAsync(() -> {
           try {
               Long init = System.currentTimeMillis();
               List<User> users = this.userRepository
                       .findAll(PageRequest.of(page - 1, limit))
                       .getContent();
               FileWriter fis = new FileWriter(file, true);
               for(int i = 0; i < users.size(); i++) {
                   if(users.get(i).getId().equals(900000l)) {
                       System.out.println("900_000");
                   }
                    fis.write(users.get(i).getCsvFormat());
               }
               Long end = System.currentTimeMillis();

               Double time =  (((end - init) * 1.0)/1000);
               System.out.println(String.format("Completed time for task: %s is: %s", taskName, time));
           } catch (Exception ex) {
               throw new RuntimeException(ex);
           }
        });
    }

}