package controller;

import model.*;
import repository.*;
import service.*;
import java.util.*;

public class MainController {

    private Scanner scanner;
    private MachineRepository machineRepo;
    private OperatorRepository operatorRepo;
    private DefectRepository defectRepo;
    private AnalyticsService analyticsService;
    private AlertService alertService;

    public MainController() {
        this.scanner = new Scanner(System.in);
        this.machineRepo = new MachineRepository();
        this.operatorRepo = new OperatorRepository();
        this.defectRepo = new DefectRepository();
        this.analyticsService = new AnalyticsService();
        this.alertService = new AlertService();
    }

    public void run() {
        displayWelcome();
        loadInitialData();
        mainMenu();
        cleanup();
    }

    private void displayWelcome() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("║" + " ".repeat(78) + "║");
        System.out.println("║" + centerText("SMART MANUFACTURING DEFECT TRACKING & ANALYTICS SYSTEM", 78) + "║");
        System.out.println("║" + centerText("Real-Time Quality Monitoring & Predictive Maintenance", 78) + "║");
        System.out.println("║" + " ".repeat(78) + "║");
        System.out.println("║" + centerText("Powered by: Java | JDBC | MySQL", 78) + "║");
        System.out.println("║" + centerText("Architecture: Layered OOP Design with MVC Pattern", 78) + "║");
        System.out.println("║" + " ".repeat(78) + "║");
        System.out.println("═".repeat(80) + "\n");
    }

    private String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
    }

    private void loadInitialData() {
        System.out.println("📦 Loading system data...\n");

        // Load sample machines
        machineRepo.addMachine(new Machine(101, "CNC-Mill-A1", "CNC_MILLING"));
        machineRepo.addMachine(new Machine(102, "Lathe-B2", "LATHE"));
        machineRepo.addMachine(new Machine(103, "Drill-C3", "DRILLING"));

        // Load sample operators
        operatorRepo.addOperator(new Operator(201, "Rajesh Kumar", "MORNING", 5));
        operatorRepo.addOperator(new Operator(202, "Priya Sharma", "AFTERNOON", 3));
        operatorRepo.addOperator(new Operator(203, "Amit Patel", "NIGHT", 7));

        System.out.println("\n✓ System initialized successfully\n");
    }

    private void mainMenu() {
        boolean running = true;

        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    recordDefectMenu();
                    break;
                case 2:
                    viewMachines();
                    break;
                case 3:
                    viewOperators();
                    break;
                case 4:
                    addMachineMenu();
                    break;
                case 5:
                    addOperatorMenu();
                    break;
                case 6:
                    runAnalytics();
                    break;
                case 7:
                    checkAlertsMenu();
                    break;
                case 8:
                    displaySummaryReport();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n✓ Shutting down system...");
                    break;
                default:
                    System.out.println("\n❌ Invalid choice! Please try again.\n");
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║" + centerText("MAIN MENU", 78) + "║");
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println("║  1. 📝 Record New Defect                                                     ║");
        System.out.println("║  2. 🏭 View All Machines                                                     ║");
        System.out.println("║  3. 👷 View All Operators                                                    ║");
        System.out.println("║  4. ➕ Add New Machine                                                       ║");
        System.out.println("║  5. ➕ Add New Operator                                                      ║");
        System.out.println("║  6. 📊 Run Comprehensive Analytics                                           ║");
        System.out.println("║  7. 🚨 Check System Alerts                                                   ║");
        System.out.println("║  8. 📈 Generate Summary Report                                               ║");
        System.out.println("║  0. 🚪 Exit System                                                           ║");
        System.out.println("╚" + "═".repeat(78) + "╝");
    }

    // RECORD DEFECT - SHOWCASING POLYMORPHISM
    private void recordDefectMenu() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("📝 RECORD NEW DEFECT");
        System.out.println("═".repeat(80));

        // Select machine
        System.out.println("\n🏭 Available Machines:");
        List<Machine> machines = machineRepo.getAllMachines();
        for (Machine m : machines) {
            System.out.println("  " + m);
        }
        int machineId = getIntInput("\nEnter Machine ID: ");

        // Select operator
        System.out.println("\n👷 Available Operators:");
        List<Operator> operators = operatorRepo.getAllOperators();
        for (Operator o : operators) {
            System.out.println("  " + o);
        }
        int operatorId = getIntInput("\nEnter Operator ID: ");

        // Select defect type
        System.out.println("\n🔧 Defect Types:");
        System.out.println("  1. ELECTRICAL (Wiring, Power issues)");
        System.out.println("  2. MECHANICAL (Gears, Bearings, Wear)");
        System.out.println("  3. SOFTWARE (Control system, Firmware)");
        int typeChoice = getIntInput("\nSelect Defect Type (1-3): ");

        // Select severity
        System.out.println("\n⚠️  Severity Levels:");
        System.out.println("  1. LOW    - Minor issue, can wait for scheduled maintenance");
        System.out.println("  2. MEDIUM - Moderate issue, schedule repair within 48 hours");
        System.out.println("  3. HIGH   - Critical issue, immediate action required");
        int severityChoice = getIntInput("\nSelect Severity (1-3): ");
        String severity = severityChoice == 3 ? "HIGH" : severityChoice == 2 ? "MEDIUM" : "LOW";

        // Get description
        scanner.nextLine();
        System.out.print("\n📄 Enter Description: ");
        String description = scanner.nextLine();

        // POLYMORPHISM IN ACTION - Create appropriate defect object
        Defect defect;
        switch (typeChoice) {
            case 1:
                defect = new ElectricalDefect(machineId, operatorId, severity);
                break;
            case 2:
                defect = new MechanicalDefect(machineId, operatorId, severity);
                break;
            case 3:
                defect = new SoftwareDefect(machineId, operatorId, severity);
                break;
            default:
                System.out.println("Invalid type. Defaulting to MECHANICAL.");
                defect = new MechanicalDefect(machineId, operatorId, severity);
        }

        defect.setDescription(description);
        defectRepo.addDefect(defect);

        // POLYMORPHISM - Different defect types show different recommendations
        System.out.println("\n" + "─".repeat(80));
        System.out.println("💡 RECOMMENDED ACTION:");
        System.out.println("   " + defect.getRecommendedAction());
        System.out.println("\n💰 ESTIMATED REPAIR COST: ₹" + String.format("%.2f", defect.getEstimatedRepairCost()));
        System.out.println("─".repeat(80));

        // Check if this triggers any alerts
        System.out.println("\n🔍 Checking alert conditions...");
        alertService.checkAlerts();

        System.out.println("\n✓ Defect recorded successfully!");
        pause();
    }

    // VIEW MACHINES
    private void viewMachines() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("🏭 ALL REGISTERED MACHINES");
        System.out.println("═".repeat(80));

        List<Machine> machines = machineRepo.getAllMachines();

        if (machines.isEmpty()) {
            System.out.println("\n⚠ No machines found in the system.");
        } else {
            System.out.println();
            for (Machine m : machines) {
                int defectCount = defectRepo.getDefectCount(m.getMachineId());
                int criticalCount = defectRepo.getHighSeverityCount(m.getMachineId());

                System.out.println(m);
                System.out.println("   └─ Total Defects: " + defectCount +
                        " | Critical Defects: " + criticalCount);
                System.out.println();
            }
        }
        pause();
    }

    // VIEW OPERATORS
    private void viewOperators() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("👷 ALL REGISTERED OPERATORS");
        System.out.println("═".repeat(80));

        List<Operator> operators = operatorRepo.getAllOperators();

        if (operators.isEmpty()) {
            System.out.println("\n⚠ No operators found in the system.");
        } else {
            System.out.println();
            for (Operator o : operators) {
                System.out.println(o);
            }
        }
        pause();
    }

    // ADD MACHINE
    private void addMachineMenu() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("➕ ADD NEW MACHINE");
        System.out.println("═".repeat(80));

        int machineId = getIntInput("\nEnter Machine ID: ");
        scanner.nextLine();

        System.out.print("Enter Machine Name: ");
        String name = scanner.nextLine();

        System.out.println("\nMachine Types:");
        System.out.println("  1. CNC_MILLING");
        System.out.println("  2. LATHE");
        System.out.println("  3. DRILLING");
        System.out.println("  4. GRINDING");
        System.out.println("  5. WELDING");
        int typeChoice = getIntInput("\nSelect Type (1-5): ");

        String[] types = {"CNC_MILLING", "LATHE", "DRILLING", "GRINDING", "WELDING"};
        String type = typeChoice >= 1 && typeChoice <= 5 ? types[typeChoice - 1] : "CNC_MILLING";

        Machine machine = new Machine(machineId, name, type);
        machineRepo.addMachine(machine);

        pause();
    }

    // ADD OPERATOR
    private void addOperatorMenu() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("➕ ADD NEW OPERATOR");
        System.out.println("═".repeat(80));

        int operatorId = getIntInput("\nEnter Operator ID: ");
        scanner.nextLine();

        System.out.print("Enter Operator Name: ");
        String name = scanner.nextLine();

        System.out.println("\nShift:");
        System.out.println("  1. MORNING (6 AM - 2 PM)");
        System.out.println("  2. AFTERNOON (2 PM - 10 PM)");
        System.out.println("  3. NIGHT (10 PM - 6 AM)");
        int shiftChoice = getIntInput("\nSelect Shift (1-3): ");

        String shift = shiftChoice == 1 ? "MORNING" : shiftChoice == 2 ? "AFTERNOON" : "NIGHT";

        int experience = getIntInput("Enter Years of Experience: ");

        Operator operator = new Operator(operatorId, name, shift, experience);
        operatorRepo.addOperator(operator);

        pause();
    }


    // RUN ANALYTICS
    private void runAnalytics() {
        System.out.println("\n📊 Running comprehensive analytics...\n");
        analyticsService.analyzeDefectPatterns();
        analyticsService.analyzeMachinePerformance();
        analyticsService.analyzeOperatorPerformance();
        pause();
    }

    // CHECK ALERTS
    private void checkAlertsMenu() {
        alertService.checkAlerts();
        alertService.displayAlerts();
        pause();
    }

    // SUMMARY REPORT
    private void displaySummaryReport() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("📈 SYSTEM SUMMARY REPORT");
        System.out.println("═".repeat(80));

        Map<String, Integer> stats = analyticsService.getSummaryStats();

        System.out.println("\n📊 DEFECT STATISTICS:");
        System.out.println("   Total Defects Recorded: " + stats.getOrDefault("TOTAL", 0));
        System.out.println("   ├─ HIGH Severity:       " + stats.getOrDefault("HIGH", 0));
        System.out.println("   ├─ MEDIUM Severity:     " + stats.getOrDefault("MEDIUM", 0));
        System.out.println("   ├─ LOW Severity:        " + stats.getOrDefault("LOW", 0));
        System.out.println("   └─ Open Status:         " + stats.getOrDefault("OPEN", 0));

        System.out.println("\n🏭 SYSTEM RESOURCES:");
        System.out.println("   Registered Machines:  " + machineRepo.getAllMachines().size());
        System.out.println("   Registered Operators: " + operatorRepo.getAllOperators().size());

        System.out.println("\n💡 RECOMMENDATIONS:");
        if (stats.getOrDefault("HIGH", 0) > 0) {
            System.out.println("   ⚠️  " + stats.get("HIGH") + " HIGH severity defects require immediate attention");
        }
        if (stats.getOrDefault("TOTAL", 0) > 10) {
            System.out.println("   ⚠️  High defect count detected - consider reviewing maintenance schedule");
        }
        if (stats.getOrDefault("HIGH", 0) == 0 && stats.getOrDefault("TOTAL", 0) < 5) {
            System.out.println("   ✓  System operating normally - maintain current practices");
        }

        System.out.println("\n" + "═".repeat(80));
        pause();
    }

    // UTILITY METHODS
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.nextLine(); // clear buffer
            }
        }
    }

    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    private void cleanup() {
        scanner.close();
        utils.DBConnection.closeConnection();
        System.out.println("✓ Database connection closed");
        System.out.println("✓ System shutdown complete\n");
    }
}
