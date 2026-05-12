package internship.controller;

import internship.entity.Report;
import internship.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @PostMapping
    public Report saveReport(@Valid @RequestBody Report report) {
        return reportService.saveReport(report);
    }

    @GetMapping
    public List<Report> getAllReports() {
        return reportService.getAllReports();
    }

    @PutMapping("/{id}")
    public Report updateReport(@PathVariable Long id,
                               @Valid @RequestBody Report updatedReport) {

        List<Report> reports = reportService.getAllReports();

        for (Report report : reports) {

            if (report.getId().equals(id)) {

                report.setTitle(updatedReport.getTitle());
                report.setDescription(updatedReport.getDescription());

                return reportService.saveReport(report);
            }
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteReport(@PathVariable Long id) {

        reportService.deleteReport(id);

        return "Report deleted successfully";
    }
}