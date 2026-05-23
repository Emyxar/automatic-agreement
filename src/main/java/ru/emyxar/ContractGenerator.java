package ru.emyxar;

import com.deepoove.poi.XWPFTemplate;

import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

public class ContractGenerator {

    public static void main(String[] args) throws Exception {

        Map<String, Object> data = new HashMap<>();

        // Шапка договора
        data.put("DOGOVOR_NUMBER", "123");
        data.put("DAY", "22");
        data.put("MONTH", "мая");
        data.put("YEAR", "2026");

        // Заказчик
        data.put("CLIENT_NAME", "ООО Ромашка");
        data.put("DIRECTOR_NAME", "Иванова Ивана Ивановича");
        data.put("OSNOVANIE", "Устава");

        // Реквизиты
        data.put("INN", "7701234567");
        data.put("KPP", "770101001");

        data.put("LEGAL_ADDRESS",
                "г. Москва, ул. Ленина, д. 1");

        data.put("POST_ADDRESS",
                "г. Москва, ул. Ленина, д. 1");

        data.put("RS",
                "40702810900000000001");

        data.put("BANK",
                "ПАО Сбербанк");

        data.put("KS",
                "30101810400000000225");

        data.put("BIK",
                "044525225");

        data.put("OGRN",
                "1027700123456");

        data.put("EMAIL",
                "info@romashka.ru");

        data.put("PHONE",
                "+7 (999) 123-45-67");

        data.put("SIGNER",
                "И.И. Иванов");

        // Генерация
        XWPFTemplate template = XWPFTemplate
                .compile("templates/contract_template.docx")
                .render(data);

        File file = new File("result/contract_result.docx");
        File parentDir = file.getParentFile();

        if (parentDir != null && !parentDir.exists()){
            parentDir.mkdir();
        }

        FileOutputStream out = new FileOutputStream(file);
        template.write(out);

        out.close();
        template.close();

        System.out.println("Договор успешно создан!");
    }
}