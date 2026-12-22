package week3.section39;

public class InsurancePolicyApproval {

    public static char approveInsurancePolicy(int age, char drivingRecord, int creditScore) {

        if (drivingRecord != 'G' && drivingRecord != 'P') {
            return 'E';
        } else if (age >= 25 && age <= 65 && drivingRecord == 'G' && creditScore >= 700) {
            return 'A';
        } else {
            return 'D';
        }
    }

    public static void main(String[] args) {

        System.out.println(approveInsurancePolicy(35, 'G', 720));
        System.out.println(approveInsurancePolicy(22, 'P', 680));
        System.out.println(approveInsurancePolicy(55, 'G', 750));
        System.out.println(approveInsurancePolicy(27, 'F', 710));

    }
}
