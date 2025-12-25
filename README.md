# MedEchoLite (No-DB Spring Boot App)

A tiny Spring Boot/Thymeleaf app for doctors to enter echo parameters and generate a computed report. **All logic & ranges are hardcoded**; no database or ORM is used.

## How to run (IntelliJ IDEA)

1. Open the folder `MedEchoLite` in IntelliJ IDEA.
2. Make sure you have JDK 17+ installed and set as project SDK.
3. Run the Maven goal: `mvn spring-boot:run` (or run the `MedEchoLiteApplication` class).
4. Visit `http://localhost:8080`

## What it does

- Presents a multi-section form (Patient, Echo, Mitral, Pulmonic, Tricuspid, Diastolic, GLS, TAPSE, Carotid).
- Computes derived metrics (BMI, MV E/A, MV Area by PHT = 220/PHT, FS% if LVIDd/LVIDs given).
- Flags each value vs baked-in reference ranges.
- Interprets carotid stenosis severity using PSV/EDV/ICA:CCA ratio thresholds.
- Shows a clean HTML report immediately after submission.

## No database

All data lives in memory and all reference ranges live in `ReportService`.

## Reference document

We included the requirement Word doc in `docs/MedEchoLite_Detailed_Doctor_Input_Form_Requirement.docx`.
"# MedEchoLite" 
