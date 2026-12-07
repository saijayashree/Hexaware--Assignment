enum PolicyStatus {
    DRAFT, ACTIVE, LAPSED, CANCELLED
}

 class task1 {
    public static void main(String[] args) {
        System.out.println("=== TASK 1: PolicyStatus enum ===");
        for (PolicyStatus s : PolicyStatus.values()) {
            System.out.println(s.ordinal() + " -> " + s);
        }
    }
}