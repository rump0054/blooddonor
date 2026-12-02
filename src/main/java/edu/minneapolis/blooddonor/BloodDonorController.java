package edu.minneapolis.blooddonor;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class BloodDonorController {
    @GetMapping("/")
    public String showDonorForm(Model model) {
        model.addAttribute("donor", new Donor());
        return "donor_form";
    }

    @PostMapping("/submitDonorForm")
    public String processDonorForm(@Valid Donor donor, BindingResult bindingResult, Model model) {
        if (bindingResult.hasFieldErrors()) {
            List<FieldError> fieldErrors = bindingResult.getFieldErrors();
            Map<String, String> validationErrorMap = ErrorUtils.createErrorMap(fieldErrors);
            System.out.println(validationErrorMap);
            model.addAttribute("validationErrorMap", validationErrorMap);
            return "donor_form";
        } else {

            String resultMessage;
            List<String> ineligibleReasons = new ArrayList<>();

            if (donor.getAge() < 16) {
                ineligibleReasons.add("Age must be 16 years or older");
            }

            if (donor.getWeight() < 110) {
                ineligibleReasons.add("Weight must be 110 pounds or over");
            }

            if (ineligibleReasons.isEmpty()) {
                resultMessage = "Congratulations! You are eligible for blood donation.";
            } else {
                resultMessage = "Sorry, you are not eligible for blood donation.";
                model.addAttribute("ineligibleReasons", ineligibleReasons);
            }

            model.addAttribute("resultMessage", resultMessage);
            return "results";
        }
    }
}
