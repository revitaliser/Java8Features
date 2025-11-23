package association;

public class MainClass {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setEmployeeName("Rakesh");
        employee.setEmployeeId("405");
        employee.setEmployeeExtension("900");
        WorkDetails workDetails = new WorkDetails();
        workDetails.setEmployeeExperience("Two Years");
        workDetails.setEmployeeProject("BIZPAY");
        workDetails.setEmployeeTeam("Team A");
        workDetails.setEmployeeTechStack("Java");
        employee.setWorkDetails(workDetails);
        System.out.println(employee.getEmployeeId());
        System.out.println(employee.getEmployeeExtension());
        System.out.println(employee.getWorkDetails().getEmployeeTeam());

    }
}
