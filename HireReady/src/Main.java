
public class Main {

    public static void main(String[] args) {
        String candName = "Nishant";
        int regNum = 122;
        String degree = "Btech";
        int gradYear = 2026;
        double degPercentage = 80;
        int activeBacklog = 0;
        int aptitudeCorrectAnswers = 65;
        int aptitudeTotalQuestions = 70;
        int totTestCases = 4;
        int passedTestCases = 3;
        int communicationScore = 60;
        boolean projectCompleted = true;
        boolean verifiedProfile = true;

        double aptitudePercentage = ((double) (aptitudeCorrectAnswers * 100) / aptitudeTotalQuestions);
        double codingPercentage = ((double) (passedTestCases * 100) / totTestCases);

        boolean degreeEligibility = degPercentage >= 60;
        boolean backlogEligibility = activeBacklog == 0;
        boolean graduationYearEligibility = gradYear >= 2024 && gradYear <= 2026;
        boolean aptitudeEligibility = aptitudePercentage >= 60;
        boolean codingEligibility = codingPercentage >= 70;
        boolean communicationEligibility = communicationScore >= 60;
        boolean projectEligibility = projectCompleted;
        boolean profileVerificationEligibility = verifiedProfile;

        System.out.println("Candidate Name: " + candName);
        System.out.println("Candidate Registration No: " + regNum);
        System.out.println("Candidate Degree Name: " + degree);
        System.out.println("Candidate graduation year: " + gradYear);
        System.out.println("Candidate degree Percentage: " + degPercentage);
        System.out.println("Candidate active Backlogs: " + activeBacklog);
        System.out.println("Aptitude total questions: " + aptitudeTotalQuestions);
        System.out.println("Aptitude correct answers: " + aptitudeCorrectAnswers);
        System.out.println("Coding total test cases: " + totTestCases);
        System.out.println("total passed cases: " + passedTestCases);
        System.out.println("Communication Scores: " + communicationScore);
        System.out.println("Project status: " + projectCompleted);
        System.out.println("Profile verified: " + verifiedProfile);
        System.out.println("*****************************************************************************************************************");
        System.out.println("Degree eligibility: " + degreeEligibility);
        System.out.println("Backlog eligibility: " + backlogEligibility);
        System.out.println("Graduation Year eligibility: " + graduationYearEligibility);
        System.out.println("Aptitude eligibility: " + aptitudeEligibility);
        System.out.println("Coding eligibility: " + codingEligibility);
        System.out.println("Communication eligibility: " + communicationEligibility);
        System.out.println("Project eligibility: " + projectEligibility);
        System.out.println("Profile eligibility: " + profileVerificationEligibility);
        System.out.println("******************************************************************************************************************");
        boolean eligibleToApply = false;

        if (degreeEligibility) {
            if (backlogEligibility) {
                if (graduationYearEligibility) {
                    if (aptitudeEligibility) {
                        if (codingEligibility) {
                            if (communicationEligibility) {
                                if (projectEligibility) {
                                    if (profileVerificationEligibility) {
                                        eligibleToApply = true;
                                    } else {
                                        System.out.println("Application on hold");
                                    }
                                } else {
                                    System.out.println("Application on hold");
                                }
                            } else {
                                System.out.println("Not Eligible");
                            }
                        } else {
                            System.out.println("Not Eligible");
                        }
                    } else {
                        System.out.println("Not Eligible");
                    }
                } else {
                    System.out.println("Not Eligible");
                }
            } else {
                System.out.println("Not Eligible");
            }
        } else {
            System.out.println("Not Eligible");
        }

        if (eligibleToApply) {
            System.out.println("You are eligible to apply");
        }

    }
}
