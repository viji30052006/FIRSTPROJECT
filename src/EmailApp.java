public class EmailApp {
    public static void main(String[] args) {
        Email em1 = new Email("viji", "gayu");

        em1.setAlternateEmail("viji.alt@gmail.com");
        System.out.println(em1.showInfo());
    }
}
