package org.asgardtime.rezume.bpp;

import java.lang.reflect.Field;
import java.util.Random;
import org.asgardtime.rezume.annotations.RandomEmployeeDto;
import org.asgardtime.rezume.dto.EmployeeDto;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class RandomEmployeeDtoBPP implements BeanPostProcessor {

    private static final Random RANDOM = new Random();
    private static final String RANDOM_STRING = "ЁЙФЯЦЫЧУВСКАМЕПИНРТГОЬШЛБЩДЮЗЖЭХЪёйфяцычувскамепинртгоьшлбщдюзжхэъ";
    private static final String RANDOM_EMAIL = "qazwsxedcrfvtgbyhnujmikolp";
    private static final int SIZE = 30;
    private static final int EMAIL_SIZE = 20;

    private String utilMethodForRandomString() {
        StringBuilder name = new StringBuilder();
        for(int i = 0; i < SIZE; i++) {
                int randomIndex = RANDOM.nextInt(RANDOM_STRING.length());
                name.append(RANDOM_STRING.charAt(randomIndex));
        }
        return name.toString();
    }

    private String utilMethodForRandomEmail() {
        StringBuilder email = new StringBuilder();
        for(int i = 0; i < EMAIL_SIZE; i++) {
            int randomIndex = RANDOM.nextInt(RANDOM_EMAIL.length());
            email.append(RANDOM_EMAIL.charAt(randomIndex));
        }
        String result = email.toString() + "@gmail.com";
        return result;
    }

    private String utilMethodForImage() {
        String[] imagesName = new String[]{"/images/back.png", "/images/bober.png", "/images/image.webp", "/images/windows.jpg"};
        int index = RANDOM.nextInt(imagesName.length);
        return imagesName[index];
    }


    private EmployeeDto createRandomEmployeeDto() {
        return EmployeeDto.builder()
            .firstName(utilMethodForRandomString())
            .lastName(utilMethodForRandomString())
            .image(utilMethodForImage())
            .email(utilMethodForRandomEmail()).build();
    }

    @Override
     public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        for (Field field : bean.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(RandomEmployeeDto.class)) {
                try {
                    field.setAccessible(true);
                    EmployeeDto employee = createRandomEmployeeDto();
                    field.set(bean, employee);
                    System.out.println("Для объекта " + field.getName() + " заданы рандомные значения его свойств.");
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Не удалось инициализировать поля для объекта " + field.getName() + " Ошибка: " + e.getMessage());
                }
            }
        }
        return bean;
     }
}
