package JobTitle;

import java.util.UUID;

public class JobTitleGenerator {

    public static String generateJobTitle() {

        String[] titles = {
                "QA Engineer",
                "Automation Tester",
                "DevOps Engineer",
                "Business Analyst",
                "Project Manager"
        };

        /* Random title  */
        String randomTitle = titles[(int) (Math.random() * titles.length)];

        /* Short UUID (8 CAR)  */
        String uuidPart = UUID.randomUUID().toString().substring(0, 8);

        return randomTitle + "_" + uuidPart;
    }
}