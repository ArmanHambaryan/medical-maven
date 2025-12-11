
import model.Doctor;
import model.Patient;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import storage.DoctorStorage;
import storage.PatientStorage;
import util.FileUtil;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MedicalCenterDemo implements Commands {
    private static Scanner scanner = new Scanner(System.in);
    private static PatientStorage patientStorage = FileUtil.deserializePatientStorage();
    private static DoctorStorage doctorStorage = FileUtil.deserializeDoctorStorage();

    public static void main(String[] args) {
        boolean found = true;
        while (found) {
            Commands.printCommands();
            String command = scanner.nextLine();
            switch (command) {
                case EXIT:
                    found = false;
                    break;
                case ADD_DOCTOR:
                    addDoctor();
                    FileUtil.serializeDoctorData(doctorStorage);
                    break;
                case SEARCH_DOCTOR_BY_PROFESSION:
                    System.out.println("please input doctor profession");
                    String profession = scanner.nextLine();
                    doctorStorage.searchDoctorByProfession(profession);
                    break;
                case DELETE_DOCTOR_BY_ID:
                    System.out.println("please input id ");
                    String id = scanner.nextLine();
                    doctorStorage.deleteDoctorById(id);
                    break;
                case CHANGE_DOCTOR_BY_ID:
                    System.out.println("please input doctor id ");
                    String idd = scanner.nextLine();
                    doctorStorage.changeDoctorById(idd);
                    break;
                case ADD_PATIENT:
                    addpatient();
                    FileUtil.serializePatientData(patientStorage);
                    break;
                case PRINT_ALL_PATIENTS_BY_DOCTOR:
                    System.out.println("please input doctor ");
                    String doctor = scanner.nextLine();
                    patientStorage.printByDoctor(doctor);
                    break;
                case PRINT_ALL_PATIENTS:
                    patientStorage.printAllPatients();
                    break;
                case EXPORT_PATIRNT_EXCEL:
                    exportBooksToExcel();
                    break;
                default:
                    System.out.println("wrong command try again");


            }


        }


    }

    private static void exportBooksToExcel() {
        List<Patient> patients = patientStorage.getPatients();
        if (patients.isEmpty()) {
            System.out.println("EXPORT failed, no any patients in the storage ");
            return;
        }
        System.out.println("please input folder path for export ");
        String path = scanner.nextLine();
        File folder = new File(path);
        if (folder.exists() && folder.isDirectory()) {
            Workbook workbook = new XSSFWorkbook();
            Sheet patientsheet = workbook.createSheet("Patients");
            Row header = patientsheet.createRow(0);
            header.createCell(0).setCellValue("Patient name ");
            header.createCell(1).setCellValue("Patient surname ");
            header.createCell(2).setCellValue("Patient id ");
            int rowIndex = 1;
            for (Patient patient : patients) {
                Row row = patientsheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(patient.getName());
                row.createCell(1).setCellValue(patient.getSurname());
                row.createCell(2).setCellValue(patient.getId());
            }
            File file = new File(folder, System.currentTimeMillis() + "_export.xlsx " );
            try (   FileOutputStream fileOutputStream = new  FileOutputStream(file)){
                workbook.write(fileOutputStream);
            } catch (IOException e) {
               System.out.println(e.getMessage());
            }


        } else {
            System.out.println("Invalid forder path");
        }

    }

    private static void addpatient() {
        doctorStorage.printAllDoctors();
        System.out.println("please choose doctor ");
        String doctor = scanner.nextLine();
        System.out.println("please input patient id");
        String id = scanner.nextLine();
        System.out.println("please input patient name ");
        String name = scanner.nextLine();
        System.out.println("please input patient surname");
        String surname = scanner.nextLine();
        System.out.println("please input patient phone ");
        String phone = scanner.nextLine();
        System.out.println("please input patient registerDateTime");
        String registerDateTime = scanner.nextLine();

        Patient patient = new Patient(id, name, surname, phone, doctor, registerDateTime, new Date());
        patientStorage.add(patient);
        System.out.println("Patient added successfully");

    }

    private static void addDoctor() {
        System.out.println("please input doctor id ");
        String id = scanner.nextLine();
        System.out.println("please input doctor name ");
        String name = scanner.nextLine();
        System.out.println("please input doctor surname");
        String surname = scanner.nextLine();
        System.out.println("please input doctor email ");
        String email = scanner.nextLine();
        System.out.println("please input doctor phoneNumber ");
        String phoneNumber = scanner.nextLine();
        System.out.println("please input doctor profession ");
        String profession = scanner.nextLine();
        Doctor doctor = new Doctor(id, name, surname, email, phoneNumber, profession);
        doctorStorage.add(doctor);
        System.out.println("Doctor added successfully ");


    }


}
