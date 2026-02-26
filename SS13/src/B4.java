import java.util.LinkedList;

class B4 {

    private LinkedList<String> queue = new LinkedList<>();
    private LinkedList<Boolean> isEmergency = new LinkedList<>();

    public void patientCheckIn(String name) {
        queue.addLast(name);
        isEmergency.addLast(false);
    }

    public void emergencyCheckIn(String name) {
        queue.addFirst(name);
        isEmergency.addFirst(true);
    }

    public void treatPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân.");
            return;
        }

        String patient = queue.removeFirst();
        boolean emergency = isEmergency.removeFirst();

        if (emergency) {
            System.out.println("Đang cấp cứu: " + patient);
        } else {
            System.out.println("Đang khám: " + patient);
        }
    }
}

