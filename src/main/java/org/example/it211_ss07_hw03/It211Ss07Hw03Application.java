package org.example.it211_ss07_hw03;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class It211Ss07Hw03Application implements CommandLineRunner {

    @Autowired
    private BankingService bankingService;
    public static void main(String[] args) {
        SpringApplication.run(It211Ss07Hw03Application.class, args);
    }
    @Override
    public void run(String... args) {

        // OTP đúng
        System.out.println(
                bankingService.withdraw(5000, "123456")
        );

        // OTP sai
//        System.out.println(
//                bankingService.withdraw(5000, "999999")
//        );

        // OTP rỗng
//        System.out.println(
//                bankingService.transfer("Linh", 1000, "")
//        );

        // Không cần OTP
        System.out.println(
                bankingService.getBalance()
        );
    }
}
