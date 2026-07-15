package org.eclipse.jakarta.infrastracture.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.eclipse.jakarta.dto.ReportDto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReportRepositoryTest {
	
	private ReportRepository reportRepository;
	
	private ReportDto testReport1;
	private ReportDto testReport2;
	
	@BeforeEach
	void setUp() {
		reportRepository = new ReportRepository();

		testReport1 = new ReportDto();
		testReport1.setTitle("Test Report 1");
		testReport1.setDetail("This is the first report.");
		
		testReport2 = new ReportDto();
		testReport2.setTitle("Test Report 2");
		testReport2.setDetail("This is the second report.");	
	}
	
	@AfterEach
	void tearDown() {
		reportRepository = null;
		testReport1 = null;
		testReport2 = null;
	}
	
	/**
	 * Should create a report. Report should exist in the repository
	 * after creation.
	 */
	@Test
	void testCreate() {
		reportRepository.create(testReport1);
				
		assertEquals(1, reportRepository.findAll().size());
				
		ReportDto savedReport = reportRepository.read(testReport1.getId());
				
		assertNotNull(savedReport, "Saved report should be retrievable by its ID");
		assertEquals(1, savedReport.getId(), "The first report's ID should be 1");
		assertEquals("Test Report 1", savedReport.getTitle());
		assertEquals("This is the first report.", savedReport.getDetail());
	}
	
	/**
	 * Should create two reports. Two reports should exist in the repository
	 * after creation.
	 */
	@Test
	void testMultipleCreate() {
		reportRepository.create(testReport1);
		reportRepository.create(testReport2);
		assertEquals(2, reportRepository.findAll().size());
	}	
	
	/**
	 * Should find by ID and return report with correct title and details.
	 */
	@Test
	void testRead() {
		reportRepository.create(testReport1);
		reportRepository.create(testReport2);
		
		ReportDto retrievedReport = reportRepository.read(2);
		assertNotNull(retrievedReport, "Report with ID 2 should be found");
		assertEquals("Test Report 2", retrievedReport.getTitle());
		assertEquals("This is the second report.", retrievedReport.getDetail());
		assertEquals(2, retrievedReport.getId());
	}
	
	/**
	 * Should update selected report. Title and detail should reflect changes.
	 * Report should still be readable by id after update.
	 */
	@Test
	void testUpdate() {
		reportRepository.create(testReport1);
		int id = testReport1.getId();
		
		String newTitle = "Updated title";
		String newDetail = "Updated details";
		reportRepository.update(testReport1, newTitle, newDetail);
		
		assertEquals(newTitle, testReport1.getTitle(), "The title should be updated");
		assertEquals(newDetail, testReport1.getDetail(), "The detail should be updated");
		
		ReportDto updatedReport = reportRepository.read(id);
		assertNotNull(updatedReport, "The report should still be findable by its ID");
		assertEquals(newTitle, updatedReport.getTitle());
		
		assertEquals(1, reportRepository.findAll().size());
	}
	
	/**
	 * Should delete the created test report and return null when searching for the deleted report.
	 * Repository should be empty after deleting the only report.
	 */
	@Test
	void testDelete() {
		reportRepository.create(testReport1);
		int id = testReport1.getId();
		
		reportRepository.delete(testReport1);
		
		assertNull(reportRepository.read(id), "Test report 1 should be null after delete");
		assertEquals(0, reportRepository.findAll().size());
	}
	
	/**
	 * Should delete the created test reports and return null when searching for deleted reports.
	 * Repository size should update after every delete.
	 */
	@Test
	void testMultipleDelete() {
		reportRepository.create(testReport1);
		reportRepository.create(testReport2);
		
		reportRepository.delete(testReport1);
		assertNull(reportRepository.read(1), "Test report 1 should be null after delete");
		assertEquals(1, reportRepository.findAll().size());
		
		reportRepository.delete(testReport2);
		assertNull(reportRepository.read(2), "Test report 2 should be null after delete");
		assertEquals(0, reportRepository.findAll().size());
	}
}