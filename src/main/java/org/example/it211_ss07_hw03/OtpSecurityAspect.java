package org.example.it211_ss07_hw03;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    @Around("@annotation(org.example.it211_ss07_hw03.RequiresOTP)")
    public Object verifyOtp(ProceedingJoinPoint joinPoint) throws Throwable {

        Object[] args = joinPoint.getArgs();

        String otp = null;

        for (Object arg : args) {

            if (arg instanceof String) {

                otp = (String) arg;

            }
        }

        // Chặn OTP null hoặc rỗng
        if (otp == null || otp.trim().isEmpty()) {

            throw new RuntimeException(
                    "Giao dịch thất bại: OTP không được để trống"
            );

        }

        // Giả lập OTP đúng
        if (!"123456".equals(otp)) {

            throw new RuntimeException(
                    "Giao dịch thất bại: OTP không hợp lệ"
            );

        }

        return joinPoint.proceed();
    }
}