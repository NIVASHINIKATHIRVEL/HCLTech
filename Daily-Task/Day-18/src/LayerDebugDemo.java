
class Repository {

    public String getStudentName() {

        return "Nivashini";
    }
}

class Service {

    Repository repository = new Repository();

    public String getStudent() {

        return repository.getStudentName();
    }
}

class Controller {

    Service service = new Service();

    public void displayStudent() {

        String name = service.getStudent();

        System.out.println("Student Name: " + name);
    }
}

public class LayerDebugDemo {

    public static void main(String[] args) {

        Controller controller = new Controller();

        controller.displayStudent();
    }
}
