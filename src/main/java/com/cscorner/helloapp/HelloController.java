package com.cscorner.helloapp;

import com.cscorner.helloapp.model.Patient;
import com.cscorner.helloapp.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloController {

    @GetMapping("/")
    public String showLogin() {
        return "login";
    }

    @Autowired
    private PatientService patientService;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        if(username.equals("admin") && password.equals("1234")) {
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Invalid login");
            return "login";
        }
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        model.addAttribute("patients", patientService.getPatients());
        model.addAttribute("totalAdmissions", patientService.totalAdmissions());
        model.addAttribute("admissionsLast28Days", patientService.admissionsLast28Days());
        model.addAttribute("totalDeaths", patientService.totalDeaths());
        model.addAttribute("pendingCommitments", patientService.pendingCommitments());
        return "dashboard";
    }

    @GetMapping("/admission")
    public String showAdmission() {
        return "admission";
    }

    @PostMapping("/submitAdmission")
    public String submitAdmission(@RequestParam String name,
                                 @RequestParam int age,
                                 @RequestParam(required = false) String dateOfBirth,
                                 @RequestParam(required = false) String memoNumber,
                                 @RequestParam(required = false) String aadharNumber,
                                 @RequestParam(required = false) String guardianName,
                                 @RequestParam(required = false) String guardianSignature,
                                 Model model) {

        Patient p = new Patient();
        p.setName(name);
        p.setAge(age);
        try {
            if(dateOfBirth != null && !dateOfBirth.isEmpty())
                p.setDateOfBirth(java.time.LocalDate.parse(dateOfBirth));
        } catch (Exception ignored) {}
        p.setMemoNumber(memoNumber);
        p.setAadharNumber(aadharNumber);
        p.setGuardianName(guardianName);
        p.setGuardianSignature(guardianSignature);

        patientService.addPatient(p);

        model.addAttribute("name", name);
        return "success";
    }
}