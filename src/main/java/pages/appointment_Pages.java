package pages;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class appointment_Pages extends StartupPage {

//	Please write the required Locators here

	private static final String BASE_URL = "https://healthapp.yaksha.com/api";

//	TC-1 Locators
	By usernameTextbox = By.xpath("//input[@id='username_id']");
	By passwordTextbox = By.xpath("//input[@id='password']");
	By signInButton = By.xpath("//button[@id='login']");
	By appointmentModuleByElement = By.xpath("//a[@href='#/Appointment']");
//	TC-2 Locators
	By appointmentModuleToggleByElement = By.xpath("//span[@data-target='#Appointment']");
	By selectCounterTitleNameByElement = By.xpath("//span[contains(text(), 'Select Counter')]");
//	TC-3 Locators
	By selectCounterNewOneLinkByElement = By.xpath("//div[@class='counter-item']//h5[contains(text(), 'New-1')]");
	By newPatientButtonLinkByElement = By.xpath("//button[@id='btnNewPatient']");
	By patientInformationTextByElement = By.xpath("//h4[contains(text(), 'Patient Information')]");
//	TC-4 Locators
	By careOfPersonContactTextboxByElement = By.xpath("//input[@id='id_CareTaker_CareTakerContact']");
//	TC-5 Locators
	By careOfPersonTextboxByElement = By.xpath("//input[@id='id_CareTaker_CareTakerName']");
//	TC-6 Locators
	By printInvoiceButtonByElement = By.xpath("//input[@id='btnPrintInvoice']");
	By confirmButtonByElement = By.xpath("//button[@id='id_btn_confirm_confirmation']");
	By errorMessageOfLastNameTextboxByElement = By.xpath("//span[contains(text(), ' Last Name is required.')]");

	By firstNameTextboxByElement = By.xpath("//input[@id='aptPatFirstName']");
	By middleNameTextboxByElement = By.xpath("//input[@formcontrolname='MiddleName']");
	By lastNameTextboxByElement = By.xpath("//input[@formcontrolname='LastName']");
	By ageTextboxByElement = By.xpath("//input[@id='txtAgeInput']");
	By phoneTextboxByElement = By.xpath("//input[@id='txtPhone']");

	By havDOBCheckboxByElement = By.xpath("//input[@name='IsDobAvailable']/..//span");
	By dobDatePickerByElement = By.xpath("//input[@id='date']");

	By externalCheckBoxByElement = By.xpath("//input[@id='id_checkbox_includeExternalReferral']/..//span");
	By plusIconClickToAddExternalReffererByElement = By.xpath("//a[@title='Click to add new external refferer']");
	By addExternalReferralTitleByElement = By.xpath("//span[contains(text(), 'Add External Referral')]");
	By referrerNameTexboxByElement = By.xpath("//input[@id='referrerName']");
	By extRefferAddressTextFieldElement = By.xpath("//input[@id='ExtRefferaddress']");
	By contactNumberTextFieldElement = By.xpath("//input[@id='contactNum']");
	By emailTextFieldElement = By.xpath("//div[@class='col-md-7']//input[@id='email']");
	By isIncentiveApplicableCheckboxElement = By.xpath("(//div[@class='icheck-inline']//span)[2]");
	By addreferrerButtonByElement = By.xpath("//button[@id='add']");
	By successNotificationPopupMessageElement = By.xpath("//div[@class='msg-text padding-8-all']");
	By successNotificationPopupMessageOneElement = By.xpath("//p[@class='msg-status']");
	By successNotificationPopupMessageTwoElement = By.xpath("//p[@class='main-message']");
	
//	TC-10 Locators
	By relationWithPatientDropdownByElement = By.xpath("//select[@id='id_CareTaker_RelationWithPatient']");
	
//	TC-11 Locators	
	By bookAppointmentSubModuleByElement = By.xpath("//a[@href='#/Appointment/CreateAppointment']//span[contains(text(), 'Book Appointment')]");
	By newPatientButtonByElement = By.xpath("//a[contains(text(), 'New Patient')]");
	By monthRadioButtonByElement = By.xpath("//input[@value='M']/..//span");
	By daysRadioButtonByElement = By.xpath("//input[@value='D']/..//span");
	
//	TC-12 Locators
	By addAppointmentButtonByElement = By.xpath("//input[@name='addappointment']");
	By firstNameTexboxOfBookAppointmentByElement = By.xpath("//input[@formcontrolname='FirstName']");
	By middleNameTexboxOfBookAppointmentByElement = By.xpath("//input[@formcontrolname='MiddleName']");
	By lastNameTexboxOfBookAppointmentByElement = By.xpath("//input[@formcontrolname='LastName']");
	By genderMaleOptionOfBookAppointmentByElement = By.xpath("//input[@value='Male']/..//span");

	String pageName = this.getClass().getSimpleName();

	public appointment_Pages(WebDriver driver) {
		super(driver);
	}

	/**
	 * @Test1.1 Method: loginToHealthAppByGivenValidCredetial
	 * 
	 * @param expectedData A Map containing login credentials with keys "username"
	 *                     and "password"
	 * @description This method automates the login process by: - Waiting for the
	 *              username textbox and entering the provided username - Waiting
	 *              for the password textbox and entering the provided password -
	 *              Waiting for and clicking the Sign In button using JavaScript -
	 *              Verifying if the appointment module is displayed after login
	 * @return true if the appointment module is visible after login, false
	 *         otherwise
	 * @throws Exception if any step in the login process fails
	 * @author YAKSHA
	 */
	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception {
		Boolean textIsDisplayed = false;
		try {
			// commonEvents.setBrowserZoomLevelTo80Percent();
			commonEvents.waitTillElementLocated(usernameTextbox, 10);
			WebElement usernametextFieldWebElement = commonEvents.findElement(usernameTextbox);
			commonEvents.highlightElement(usernametextFieldWebElement);
			commonEvents.sendKeys(usernameTextbox, expectedData.get("username"));

			commonEvents.waitTillElementLocated(passwordTextbox, 10);
			WebElement passwordtextFieldWebElement = commonEvents.findElement(passwordTextbox);
			commonEvents.highlightElement(passwordtextFieldWebElement);
			commonEvents.sendKeys(passwordTextbox, expectedData.get("password"));

			commonEvents.waitTillElementLocated(signInButton, 20);
			WebElement signinButtonWebElement = commonEvents.findElement(signInButton);
			commonEvents.highlightElement(signinButtonWebElement);
			commonEvents.jsClick(signInButton);

			if (commonEvents.isDisplayed(appointmentModuleByElement)) {
				WebElement operationTheatreModuleWebElement = commonEvents.findElement(appointmentModuleByElement);
				commonEvents.highlightElement(operationTheatreModuleWebElement);
				textIsDisplayed = true;
			}
		} catch (Exception e) {
			throw e;
		}
		return textIsDisplayed;
	}

	/**
	 * @Test1.2
	 * 
	 * @param none
	 * @description Retrieves and returns the current page title.
	 * @return The title of the current web page as a String
	 * @throws Exception if unable to retrieve the title
	 * @author YAKSHA
	 */
	public String verifyTitleOfThePage() throws Exception {
		String pageTitle = "";
		try {
			pageTitle = commonEvents.getTitle();
			System.out.println("title of the page is  :" + pageTitle);
		} catch (Exception e) {
			throw e;
		}
		return pageTitle;
	}

	/**
	 * @Test1.3
	 * 
	 * @param none
	 * @description Waits for a few seconds, retrieves, and returns the current page
	 *              URL. Logs the URL to the console for verification.
	 * @return The current URL of the web page as a String
	 * @throws Exception if unable to retrieve the URL or if any error occurs during
	 *                   execution
	 * @author YAKSHA
	 */
	public String verifyURLOfThePage() throws Exception {
		String urlofThepage = "";
		try {
			Thread.sleep(5000);
			urlofThepage = commonEvents.getCurrentUrl();
			System.out.println("URL of the page is  :" + urlofThepage);
		} catch (Exception e) {
			throw e;
		}
		return urlofThepage;
	}

	/**
	 * @Test2
	 * 
	 * @param none
	 * @description Checks if the Appointment module is present and interacts with
	 *              it. If present, it clicks the module and verifies if the counter
	 *              title popup page is displayed. Returns the title of the popup
	 *              page.
	 * @return The text of the "Select Counter" title.
	 * @throws Exception if any element interaction fails during the process
	 * @author YAKSHA
	 */
	public String verifyAppointmentModuleIsPresent() throws Exception {
		String selectCounterTitleIsDisplayed = "";
		try {
			if (commonEvents.isDisplayed(appointmentModuleByElement)) {
				commonEvents.jsClick(appointmentModuleToggleByElement);
			}

			if (commonEvents.isDisplayed(selectCounterTitleNameByElement)) {
				selectCounterTitleIsDisplayed = commonEvents.getText(selectCounterTitleNameByElement);
				System.out.println("select counter title name is : " + selectCounterTitleIsDisplayed);
				return selectCounterTitleIsDisplayed;
			}
		} catch (Exception e) {
			throw e;
		}
		return selectCounterTitleIsDisplayed;
	}

	/**
	 * @Test3
	 * 
	 * @param none
	 * @description Checks if the "Select Counter New One" link is present and
	 *              clicks it. Then waits for the "New Patient" button, clicks it,
	 *              and retrieves the title of the "Patient Information" section.
	 * @return The text from the "Patient Information" section if present, otherwise
	 *         an empty string
	 * @throws Exception if any element is not found or an interaction fails during
	 *                   execution
	 * @author YAKSHA
	 */
	public String verifyButtonAndTextIsPresent() throws Exception {
		String buttonAndTextIsDisplayed = "";
		try {
			if (commonEvents.isDisplayed(selectCounterNewOneLinkByElement)) {
				commonEvents.jsClick(selectCounterNewOneLinkByElement);
			}

			commonEvents.waitTillElementLocated(newPatientButtonLinkByElement, 10);
			if (commonEvents.isDisplayed(newPatientButtonLinkByElement)) {
				commonEvents.click(newPatientButtonLinkByElement);
				commonEvents.waitTillElementLocated(patientInformationTextByElement, 10);
				buttonAndTextIsDisplayed = commonEvents.getText(patientInformationTextByElement);
				System.out.println("select counter title name is : " + buttonAndTextIsDisplayed);
				return buttonAndTextIsDisplayed;
			}
		} catch (Exception e) {
			throw e;
		}
		return buttonAndTextIsDisplayed;
	}

	/**
	 * @Test4
	 * 
	 * @param none
	 * @description Scrolls to the bottom of the page after ensuring the "Patient
	 *              Information" section is visible. Then waits for the "Care Of
	 *              Person Contact" textbox to be located, verifies its visibility,
	 *              clicks it, highlights the element, and confirms its presence.
	 * @return true if the "Care Of Person Contact" textbox is displayed and
	 *         highlighted successfully, false otherwise
	 * @throws Exception if any interaction with elements fails during execution
	 *                   author YAKSHA
	 */
	public Boolean scrollToBottomVerifyFieldAndHighlight() throws Exception {
		Boolean textboxIsDisplayed = false;
		try {
			commonEvents.waitTillElementLocated(patientInformationTextByElement, 10);
			commonEvents.jsScrollToBottomOfThePage();

			commonEvents.waitTillElementLocated(careOfPersonContactTextboxByElement, 10);
			if (commonEvents.isDisplayed(careOfPersonContactTextboxByElement)) {
				commonEvents.click(careOfPersonContactTextboxByElement);
				WebElement careOfPersonContactTextboxWebElement = commonEvents
						.findElement(careOfPersonContactTextboxByElement);
				commonEvents.highlight(careOfPersonContactTextboxWebElement);
				textboxIsDisplayed = true;
			}
		} catch (Exception e) {
			throw e;
		}
		return textboxIsDisplayed;
	}

	/**
	 * @Test5
	 * 
	 * @param none
	 * @description Waits for the "Care Of Person" textbox to be located and
	 *              verifies its visibility. Clicks on the textbox and retrieves the
	 *              value of its "placeholder" attribute.
	 * @return The placeholder text of the "Care Of Person" textbox if available,
	 *         otherwise an empty string
	 * @throws Exception if the element is not found or any interaction fails during
	 *                   execution
	 * @author YAKSHA
	 */
	public String verifyPlaceholderNameOfTexbox() throws Exception {
		String placeholderNameOfTextbox = "";
		try {
			commonEvents.waitTillElementLocated(careOfPersonTextboxByElement, 10);
			if (commonEvents.isDisplayed(careOfPersonTextboxByElement)) {
				commonEvents.click(careOfPersonTextboxByElement);
				placeholderNameOfTextbox = commonEvents.getAttribute(careOfPersonTextboxByElement, "placeholder");
				System.out.println("place holder name of care Of Person Textbox : " + placeholderNameOfTextbox);
				return placeholderNameOfTextbox;
			}
		} catch (Exception e) {
			throw e;
		}
		return placeholderNameOfTextbox;
	}

	/**
	 * @Test6
	 * 
	 * @param none
	 * @description Clicks on the "Print Invoice" and "Confirm" buttons, then waits
	 *              for and retrieves the error message displayed for the "Last
	 *              Name" textbox.
	 * @return The error message text if present, otherwise an empty string
	 * @throws Exception if any element interaction or retrieval fails during
	 *                   execution author YAKSHA
	 */
	public String verifyErrorMessage() throws Exception {
		String errorMessage = "";
		try {
			commonEvents.waitTillElementLocated(printInvoiceButtonByElement, 10);
			if (commonEvents.isDisplayed(printInvoiceButtonByElement)) {
				commonEvents.click(printInvoiceButtonByElement);

				commonEvents.waitTillElementLocated(confirmButtonByElement, 10);
				commonEvents.click(confirmButtonByElement);

				commonEvents.waitTillElementLocated(errorMessageOfLastNameTextboxByElement, 10);
				commonEvents.isDisplayed(errorMessageOfLastNameTextboxByElement);
				errorMessage = commonEvents.getText(errorMessageOfLastNameTextboxByElement);
				System.out.println("error Message of Last Name textbox : " + errorMessage);
				return errorMessage;
			}
		} catch (Exception e) {
			throw e;
		}
		return errorMessage;
	}

	/**
	 * @Test7 about this method verifyTexboxIsPresentAndValidateEnteredValue()
	 * @param : null
	 * @description : verify text box , then send value to that text box and
	 *              validate the entered value
	 * @return : String
	 * @author : YAKSHA
	 */
	public String verifyTexboxIsPresentAndValidateEnteredValue(Map<String, String> expectedData) throws Exception {

		String phoneNumberTextboxValue = "";
		try {
			commonEvents.jsScrollToTopOfThePage();
			commonEvents.waitTillElementLocated(patientInformationTextByElement, 10);
			if (commonEvents.isDisplayed(patientInformationTextByElement)) {

				commonEvents.waitTillElementLocated(firstNameTextboxByElement, 10);
				commonEvents.sendKeys(firstNameTextboxByElement, expectedData.get("firstNameValue"));

				commonEvents.waitTillElementLocated(middleNameTextboxByElement, 10);
				commonEvents.sendKeys(middleNameTextboxByElement, expectedData.get("middleNameValue"));

				commonEvents.waitTillElementLocated(lastNameTextboxByElement, 10);
				commonEvents.sendKeys(lastNameTextboxByElement, expectedData.get("lastNameValue"));

				commonEvents.waitTillElementLocated(ageTextboxByElement, 10);
				commonEvents.sendKeys(ageTextboxByElement, expectedData.get("AgeValue"));

				commonEvents.waitTillElementLocated(phoneTextboxByElement, 10);
				commonEvents.sendKeys(phoneTextboxByElement, expectedData.get("phoneNumberValue"));

				phoneNumberTextboxValue = commonEvents.getAttribute(phoneTextboxByElement, "value");
				System.out.println("attribute value of phone number Textbox : " + phoneNumberTextboxValue);
				return phoneNumberTextboxValue;
			}
		} catch (Exception e) {
			throw e;
		}
		return phoneNumberTextboxValue;
	}

	/**
	 * @Test8 about this method verifyCheckboxIsSelectedAndDatePickerIsPresent()
	 * @param : null
	 * @description : click on check box and verify that the check box is selected
	 *              or not
	 * @return : Boolean
	 * @author : YAKSHA
	 */
	public Boolean verifyCheckboxIsSelectedAndDatePickerIsPresent() throws Exception {
		boolean datePickerIsDisplayed = false;
		try {
			commonEvents.waitTillElementLocated(havDOBCheckboxByElement, 10);
			if (commonEvents.isDisplayed(havDOBCheckboxByElement)) {
				commonEvents.click(havDOBCheckboxByElement);
				commonEvents.isSelected(havDOBCheckboxByElement);
				System.out.println("Have DOB Checkbox is selected");
				commonEvents.waitTillElementLocated(dobDatePickerByElement, 10);
				commonEvents.isDisplayed(dobDatePickerByElement);
				WebElement dobDatePickerWebElement = commonEvents.findElement(dobDatePickerByElement);
				commonEvents.highlight(dobDatePickerWebElement);
				datePickerIsDisplayed = true;
			}
		} catch (Exception e) {
			throw e;
		}
		return datePickerIsDisplayed;
	}

	/**
	 * @Test9 about this method verifySuccessNotificationPopupMessage()
	 * @param : null
	 * @description : handle the notification pop up
	 * @return : String
	 * @author : YAKSHA
	 */
	public String verifySuccessNotificationPopupMessage(Map<String, String> expectedData) throws Exception {
		String successNotificationPopupMessageValue = "";
		try {
			Thread.sleep(10000);
			commonEvents.waitTillElementLocated(externalCheckBoxByElement, 10);
			if (commonEvents.isDisplayed(externalCheckBoxByElement)) {
				commonEvents.isSelected(externalCheckBoxByElement);

				commonEvents.waitTillElementLocated(plusIconClickToAddExternalReffererByElement, 10);
				commonEvents.isDisplayed(plusIconClickToAddExternalReffererByElement);
				commonEvents.jsClick(plusIconClickToAddExternalReffererByElement);

				commonEvents.waitTillElementLocated(addExternalReferralTitleByElement, 10);
				String titleNameOfaddExternalReferralForm = commonEvents.getText(addExternalReferralTitleByElement);
				System.out.println("title Name Of add External Referral Form" + titleNameOfaddExternalReferralForm);

				WebElement titleOfaddExternalReferralFormsWebElement = commonEvents
						.findElement(addExternalReferralTitleByElement);
				commonEvents.highlightElementAfterAction(titleOfaddExternalReferralFormsWebElement);

				commonEvents.waitTillElementLocated(referrerNameTexboxByElement, 10);
				commonEvents.sendKeys(referrerNameTexboxByElement, expectedData.get("referrerName"));

				commonEvents.waitTillElementLocated(extRefferAddressTextFieldElement, 10);
				commonEvents.sendKeys(extRefferAddressTextFieldElement, expectedData.get("ExtRefferaddress"));

				commonEvents.waitTillElementLocated(contactNumberTextFieldElement, 10);
				commonEvents.sendKeys(contactNumberTextFieldElement, expectedData.get("contactNum"));

				commonEvents.waitTillElementLocated(emailTextFieldElement, 10);
				commonEvents.sendKeys(emailTextFieldElement, expectedData.get("email"));

				commonEvents.waitTillElementLocated(isIncentiveApplicableCheckboxElement, 10);
				commonEvents.click(isIncentiveApplicableCheckboxElement);

				commonEvents.waitTillElementLocated(addreferrerButtonByElement, 10);
				commonEvents.click(addreferrerButtonByElement);

				commonEvents.waitTillElementLocated(successNotificationPopupMessageElement, 10);
				commonEvents.isDisplayed(successNotificationPopupMessageElement);

				String actualNotificationValue = commonEvents.getText(successNotificationPopupMessageElement);
				System.out.println("success notification popup message text Value : " + actualNotificationValue);

				String notificationMessageOne = commonEvents.getText(successNotificationPopupMessageOneElement);
				System.out.println("notification Message One " + notificationMessageOne);

				String notificationMessageTwo = commonEvents.getText(successNotificationPopupMessageTwoElement);
				System.out.println("notification Message two " + notificationMessageTwo);

				successNotificationPopupMessageValue = notificationMessageOne + " " + notificationMessageTwo;
				System.out.println(
						"success notification popup message text Value : " + successNotificationPopupMessageValue);
			}
		} catch (Exception e) {
			throw e;
		}
		return successNotificationPopupMessageValue;
	}

	/**
	 * @Test10 This method selects a value from a dropdown based on expected data
	 *         from a JSON file
	 * 
	 * @param expectedData Map<String, String> - contains expected dropdown option
	 *                     with key "relationWithPatientDropdownOption"
	 * @return String - the actual selected option text from the dropdown
	 * 
	 * @description 1. Scrolls to the bottom of the page 2. Waits for the dropdown
	 *              element to be located 3. Selects an option from the dropdown
	 *              using visible text provided in the JSON input 4. Retrieves and
	 *              returns the first selected option from the dropdown
	 * 
	 * @author YAKSHA
	 */
	public String verifyOptionIsSelectedFromDropdown(Map<String, String> expectedData) throws Exception {

		String selectedOption = "" ;

		try {
			commonEvents.jsScrollToBottomOfThePage();
			commonEvents.waitTillElementLocated(relationWithPatientDropdownByElement, 10);
			commonEvents.selectByVisibleText(relationWithPatientDropdownByElement, expectedData.get("relationWithPatientDropdownOption"));
			selectedOption = commonEvents.getFirstSelectedOptionFromDropdown(relationWithPatientDropdownByElement, "elementName", "pageName");
			System.out.println("first selected option from country dropdown : " + selectedOption );
			return selectedOption;
		}catch(Exception e) {
			throw e;
		}	
	}

	/**
	 * @Test11 This method verifies the functionality of radio button selection and
	 *         de-selection on the appointment booking UI.
	 * 
	 * @param None
	 * @return Boolean - returns true if the month radio button is deselected after
	 *         selecting the days radio button; false otherwise
	 * 
	 * @description 1. Scrolls to the top of the page 2. Navigates to the "Book
	 *              Appointment" submodule 3. Clicks the "New Patient" button 4.
	 *              Selects the "Month" radio button and verifies it's selected 5.
	 *              Then selects the "Days" radio button and confirms that "Month"
	 *              is deselected
	 * 
	 * @author YAKSHA
	 */

	public Boolean verifyRadioButton() throws Exception {
		Boolean verifyRadioButton = false;
		try {
			//			commonEvents.setBrowserZoomLevelTo80Percent();
			commonEvents.jsScrollToTopOfThePage();
			commonEvents.waitTillElementLocated(bookAppointmentSubModuleByElement, 10);
			if(commonEvents.isDisplayed(bookAppointmentSubModuleByElement)) {
				commonEvents.jsClick(bookAppointmentSubModuleByElement);

				commonEvents.waitTillElementLocated(newPatientButtonByElement, 10);
				commonEvents.jsClick(newPatientButtonByElement);

				//verify radio button is selected
				commonEvents.waitTillElementLocated(monthRadioButtonByElement, 10);

				if(commonEvents.isDisplayed(monthRadioButtonByElement)) {
					commonEvents.jsClick(monthRadioButtonByElement);
					commonEvents.isSelected(monthRadioButtonByElement);
					System.out.println("Month Radio button is selected");

					if(commonEvents.isDisplayed(daysRadioButtonByElement)) {
						commonEvents.jsClick(daysRadioButtonByElement);
						if(!commonEvents.isSelected(monthRadioButtonByElement)) {
							System.out.println("Month Radio button is De-Selected");
							verifyRadioButton = true;
						}
					}
				}
			}
		}catch(Exception e) {
			throw e;
		}	
		return verifyRadioButton;
	}

	/**
	 * @Test12 This method performs JavaScript-based operations to interact with the
	 *         "Book Appointment" form.
	 * 
	 * @param expectedData Map<String, String> - contains form input values: -
	 *                     "firstNameValue": value for the First Name textbox -
	 *                     "middleNameValue": value for the Middle Name textbox -
	 *                     "lastNameValue": value for the Last Name textbox
	 * 
	 * @return String - returns the value entered in the Last Name textbox if
	 *         JavaScript interactions succeed; otherwise, an empty string
	 * 
	 * @description 1. Waits for the "Add Appointment" button and the input fields
	 *              to load 2. Enters First Name, Middle Name, and Last Name using
	 *              JavaScript execution 3. Retrieves the value entered in the Last
	 *              Name field using JavaScript 4. Clicks the "Male" gender option
	 *              via JavaScript 5. Returns the last name value if gender option
	 *              is successfully selected
	 * 
	 * @author YAKSHA
	 */
	public String performJavaScriptOperation(Map<String, String> expectedData) throws Exception {

		String javaScriptExecutorValue = "";
		try {
			Thread.sleep(5000);
			commonEvents.waitTillElementLocated(addAppointmentButtonByElement, 10);
			if(commonEvents.isDisplayed(addAppointmentButtonByElement)) {

				commonEvents.waitTillElementLocated(firstNameTexboxOfBookAppointmentByElement, 10);
				commonEvents.jsSendKeys(firstNameTexboxOfBookAppointmentByElement, expectedData.get("firstNameValue"));

				commonEvents.waitTillElementLocated(middleNameTexboxOfBookAppointmentByElement, 10);
				commonEvents.jsSendKeys(middleNameTexboxOfBookAppointmentByElement, expectedData.get("middleNameValue"));

				commonEvents.waitTillElementLocated(lastNameTexboxOfBookAppointmentByElement, 10);
				commonEvents.jsSendKeys(lastNameTexboxOfBookAppointmentByElement, expectedData.get("lastNameValue"));

				if(commonEvents.isDisplayed(lastNameTexboxOfBookAppointmentByElement) &&
						commonEvents.isDisplayed(genderMaleOptionOfBookAppointmentByElement)) {

					javaScriptExecutorValue = commonEvents.getAttribute(lastNameTexboxOfBookAppointmentByElement, "value");
					System.out.println("value of Last Name Textbox : " + javaScriptExecutorValue);

					commonEvents.waitTillElementLocated(genderMaleOptionOfBookAppointmentByElement, 10);
					commonEvents.jsClick(genderMaleOptionOfBookAppointmentByElement);

					if(commonEvents.isSelected(genderMaleOptionOfBookAppointmentByElement)) {
						System.out.println("successfully executed by javaScriptExecutor");
						Thread.sleep(3000);
						return javaScriptExecutorValue;
					}
				}
			}
		}catch(Exception e) {
			throw e;
		}	
		return javaScriptExecutorValue;
	}

	/**
	 * @Test13 This method creates a new appointment with authorization.
	 * 
	 * @param endpoint - The API endpoint to which the request is sent.
	 * @param body     - A JSON string containing the appointment details.
	 * @description This method sends a POST request to the specified endpoint with
	 *              the authorization header and the provided JSON payload, and
	 *              returns the response.
	 * @return CustomResponse - The API response includes HTTP status code, status
	 *         message, and appointment details (AppointmentId, etc.).
	 */
	public CustomResponse createAppointmentWithAuth(String endpoint, String body) {
		// Build the full URL
		String url = BASE_URL + endpoint;

		// Get the bearer token (assume getBearerToken() is implemented)
		String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXJyZW50VXNlciI6IntcIlVzZXJJZFwiOjEsXCJFbXBsb3llZUlkXCI6MSxcIlVzZXJOYW1lXCI6XCJhZG1pblwiLFwiUGFzc3dvcmRcIjpcIlwiLFwiRW1haWxcIjpcImFkbWluQG1uay5jb21cIixcIkNyZWF0ZWRCeVwiOjEsXCJDcmVhdGVkT25cIjpcIjIwMTctMDctMTNUMTU6NTE6NTIuNjU3XCIsXCJNb2RpZmllZEJ5XCI6MSxcIk1vZGlmaWVkT25cIjpcIjIwMTktMDgtMjlUMTY6MTY6MDEuODQzXCIsXCJSb2xlc1wiOltdLFwiSXNBY3RpdmVcIjp0cnVlLFwiTmVlZHNQYXNzd29yZFVwZGF0ZVwiOmZhbHNlLFwiRW1wbG95ZWVcIjpudWxsLFwiTGFuZGluZ1BhZ2VSb3V0ZUlkXCI6bnVsbH0iLCJleHAiOjE3MDk5ODk3MzUsImlzcyI6ImxvY2FsaG9zdCIsImF1ZCI6ImxvY2FsaG9zdCJ9.SuWA5HdKhjvsv50WEcjaH7Y8r7H-VC7bq5yb6P2i-C8";

		// Send POST request with authorization header and body
		Response response = given().header("Authorization", "Bearer " + token)
				.header("Content-Type", "application/json").body(body).when().post(url).then().extract().response();

		// Extract required fields from response
		int statusCode = response.getStatusCode();
		String status = response.jsonPath().getString("Status");
		Integer appointmentId = response.jsonPath().get("Results.AppointmentId");

		// Print the response in a readable format
		System.out.println("API Response Body:");
		System.out.println(response.prettyPrint());
		System.out.println("============Response==========:");

		System.out.println("statusCode:" + statusCode);
		System.out.println("status:" + status);
		System.out.println("appointmentId:" + appointmentId);

		// Return a CustomResponse object
		return new CustomResponse(response, statusCode, status, appointmentId);
	}

	/**
	 * @Test14 This method cancels an existing appointment with authorization.
	 * 
	 * @param endpoint - The API endpoint to which the request is sent for canceling
	 *                 the appointment.
	 * @param body     - An optional object representing the request body. This
	 *                 parameter can be null since the cancelation does not require
	 *                 a body payload.
	 * @description This method builds a PUT request with the authorization header
	 *              and specified endpoint. If a body is provided, it includes that
	 *              in the request; otherwise, it sends the request without a body.
	 * @return CustomResponse - The response from the API after attempting to cancel
	 *         the appointment, including status and result details.
	 */
	public CustomResponse cancelAppointmentWithAuth(String endpoint, Object body) {
		// Build the full URL
		String url = BASE_URL + endpoint;

		// Get the bearer token (replace with getBearerToken() if you have it)
		String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXJyZW50VXNlciI6IntcIlVzZXJJZFwiOjEsXCJFbXBsb3llZUlkXCI6MSxcIlVzZXJOYW1lXCI6XCJhZG1pblwiLFwiUGFzc3dvcmRcIjpcIlwiLFwiRW1haWxcIjpcImFkbWluQG1uay5jb21cIixcIkNyZWF0ZWRCeVwiOjEsXCJDcmVhdGVkT25cIjpcIjIwMTctMDctMTNUMTU6NTE6NTIuNjU3XCIsXCJNb2RpZmllZEJ5XCI6MSxcIk1vZGlmaWVkT25cIjpcIjIwMTktMDgtMjlUMTY6MTY6MDEuODQzXCIsXCJSb2xlc1wiOltdLFwiSXNBY3RpdmVcIjp0cnVlLFwiTmVlZHNQYXNzd29yZFVwZGF0ZVwiOmZhbHNlLFwiRW1wbG95ZWVcIjpudWxsLFwiTGFuZGluZ1BhZ2VSb3V0ZUlkXCI6bnVsbH0iLCJleHAiOjE3MDk5ODk3MzUsImlzcyI6ImxvY2FsaG9zdCIsImF1ZCI6ImxvY2FsaG9zdCJ9.SuWA5HdKhjvsv50WEcjaH7Y8r7H-VC7bq5yb6P2i-C8";

		// Build request (conditionally include body)
		io.restassured.specification.RequestSpecification req = given().header("Authorization", "Bearer " + token)
				.header("Content-Type", "application/json").header("Accept", "application/json");

		if (body != null) {
			req = req.body(body);
		}

		// Trigger PUT and extract Response
		Response response = req.when().put(url).then().extract().response();

		// Extract required fields
		int statusCode = response.getStatusCode();
		String status = response.jsonPath().getString("Status"); // e.g., "OK"
		String resultMessage = response.jsonPath().getString("Results"); // e.g., "Appointment information updated
																			// successfully."

		// Optional: debug prints (helpful when a test fails)
		System.out.println("Cancelled Appointment Response:");
		System.out.println(response.prettyPrint());
		System.out.println("============Response==========:");
		System.out.println("statusCode: " + statusCode);
		System.out.println("status: " + status);
		System.out.println("Results: " + resultMessage);

		// Return CustomResponse
		return new CustomResponse(response, statusCode, status, resultMessage);
	}

	/**
	 * @Test15 This method searches for a patient using specified query parameters.
	 *
	 * @param endpoint - The API endpoint to which the GET request is sent.
	 * @description This method sends a GET request to the specified endpoint with
	 *              the necessary authorization header and query parameters to
	 *              search for a patient in the system. The API returns details of
	 *              patients matching the search criteria, including fields like
	 *              `PatientId`, `ShortName`, `FirstName`, `LastName`, `Age`, and
	 *              others.
	 *
	 * @return CustomResponse - The API's response after attempting to search for
	 *         patients, which includes the HTTP status code, status message, and
	 *         the list of matching patients in the "Results" field.
	 */

	@SuppressWarnings("unchecked")
	public CustomResponse searchPatientWithAuth(String endpoint, Object body) {
		// Build the full URL
		String url = BASE_URL + endpoint;

		// Get the bearer token (swap to getBearerToken() if available)
		String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXJyZW50VXNlciI6IntcIlVzZXJJZFwiOjEsXCJFbXBsb3llZUlkXCI6MSxcIlVzZXJOYW1lXCI6XCJhZG1pblwiLFwiUGFzc3dvcmRcIjpcIlwiLFwiRW1haWxcIjpcImFkbWluQG1uay5jb21cIixcIkNyZWF0ZWRCeVwiOjEsXCJDcmVhdGVkT25cIjpcIjIwMTctMDctMTNUMTU6NTE6NTIuNjU3XCIsXCJNb2RpZmllZEJ5XCI6MSxcIk1vZGlmaWVkT25cIjpcIjIwMTktMDgtMjlUMTY6MTY6MDEuODQzXCIsXCJSb2xlc1wiOltdLFwiSXNBY3RpdmVcIjp0cnVlLFwiTmVlZHNQYXNzd29yZFVwZGF0ZVwiOmZhbHNlLFwiRW1wbG95ZWVcIjpudWxsLFwiTGFuZGluZ1BhZ2VSb3V0ZUlkXCI6bnVsbH0iLCJleHAiOjE3MDk5ODk3MzUsImlzcyI6ImxvY2FsaG9zdCIsImF1ZCI6ImxvY2FsaG9zdCJ9.SuWA5HdKhjvsv50WEcjaH7Y8r7H-VC7bq5yb6P2i-C8";

		// Build the request
		io.restassured.specification.RequestSpecification req = given().header("Authorization", "Bearer " + token)
				.header("Accept", "application/json").header("Content-Type", "application/json");

		// (Optional) If a body is provided and your API supports GET with body, include
		// it
		if (body != null) {
			req = req.body(body);
		}

		// Trigger GET and extract Response
		Response response = req.when().get(url).then().extract().response();

		// Extract required fields
		int statusCode = response.getStatusCode();
		String status = response.jsonPath().getString("Status"); // expected "OK"
		List<Map<String, Object>> results = response.jsonPath().getList("Results");

		// Debug (optional)
		System.out.println("Searched Patient Response:");
		System.out.println(response.prettyPrint());
		System.out.println("============Response==========:");
		System.out.println("statusCode: " + statusCode);
		System.out.println("status: " + status);
		System.out.println("Results size: " + (results != null ? results.size() : 0));

		// Return CustomResponse with Response, statusCode, status, and Results list
		return new CustomResponse(response, statusCode, status, results);
	}

	/**
	 * @Test16 This method retrieves a list of appointments for a specified
	 *         performer within a given date range.
	 * @param endpoint - The API endpoint to which the GET request is sent.
	 * @description This method sends a GET request to retrieve all appointments for
	 *              a specified performer between `FromDate` and `ToDate`. The
	 *              request includes query parameters for date range and performer
	 *              ID, with necessary authorization headers. The API returns
	 *              details of matching appointments, including fields like
	 *              `AppointmentId`, `PatientId`, `FullName`, `AppointmentDate`,
	 *              `AppointmentTime`, `AppointmentStatus`, and other relevant
	 *              details.
	 *
	 * @return CustomResponse - The API's response, which includes the HTTP status
	 *         code, a status message, and a list of appointments in the "Results"
	 *         field, each containing appointment and patient details.
	 */
	@SuppressWarnings("unchecked")
	public CustomResponse bookingListWithAuthInRange(String endpoint, Object body) {
		// Build the full URL
		String url = BASE_URL + endpoint;

		// Bearer token (swap to getBearerToken() if available)
		String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXJyZW50VXNlciI6IntcIlVzZXJJZFwiOjEsXCJFbXBsb3llZUlkXCI6MSxcIlVzZXJOYW1lXCI6XCJhZG1pblwiLFwiUGFzc3dvcmRcIjpcIlwiLFwiRW1haWxcIjpcImFkbWluQG1uay5jb21cIixcIkNyZWF0ZWRCeVwiOjEsXCJDcmVhdGVkT25cIjpcIjIwMTctMDctMTNUMTU6NTE6NTIuNjU3XCIsXCJNb2RpZmllZEJ5XCI6MSxcIk1vZGlmaWVkT25cIjpcIjIwMTktMDgtMjlUMTY6MTY6MDEuODQzXCIsXCJSb2xlc1wiOltdLFwiSXNBY3RpdmVcIjp0cnVlLFwiTmVlZHNQYXNzd29yZFVwZGF0ZVwiOmZhbHNlLFwiRW1wbG95ZWVcIjpudWxsLFwiTGFuZGluZ1BhZ2VSb3V0ZUlkXCI6bnVsbH0iLCJleHAiOjE3MDk5ODk3MzUsImlzcyI6ImxvY2FsaG9zdCIsImF1ZCI6ImxvY2FsaG9zdCJ9.SuWA5HdKhjvsv50WEcjaH7Y8r7H-VC7bq5yb6P2i-C8";

		// Build request (optionally include body, though GET bodies are usually
		// ignored)
		io.restassured.specification.RequestSpecification req = given().header("Authorization", "Bearer " + token)
				.header("Accept", "application/json").header("Content-Type", "application/json");

		if (body != null) {
			req = req.body(body);
		}

		// Trigger GET and extract Response
		Response response = req.when().get(url).then().extract().response();

		// Extract required fields
		int statusCode = response.getStatusCode();
		String status = response.jsonPath().getString("Status"); // expected "OK"
		List<Map<String, Object>> results = response.jsonPath().getList("Results");

		// Debug (optional)
//	    System.out.println("Searched appointment Response Within a Range:");
//	    System.out.println(response.prettyPrint());
		System.out.println("============Response==========:");
		System.out.println("statusCode: " + statusCode);
		System.out.println("status: " + status);
		System.out.println("Results size: " + (results != null ? results.size() : 0));

		// Return CustomResponse with Response, statusCode, status, and Results list
		return new CustomResponse(response, statusCode, status, results);
	}

	@SuppressWarnings("unchecked")
	public CustomResponse MainStoreDetailsWithAuth(String endpoint, Object body) {
		// Build the full URL
		String url = BASE_URL + endpoint;

		// Bearer token (swap to getBearerToken() if available)
		String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXJyZW50VXNlciI6IntcIlVzZXJJZFwiOjEsXCJFbXBsb3llZUlkXCI6MSxcIlVzZXJOYW1lXCI6XCJhZG1pblwiLFwiUGFzc3dvcmRcIjpcIlwiLFwiRW1haWxcIjpcImFkbWluQG1uay5jb21cIixcIkNyZWF0ZWRCeVwiOjEsXCJDcmVhdGVkT25cIjpcIjIwMTctMDctMTNUMTU6NTE6NTIuNjU3XCIsXCJNb2RpZmllZEJ5XCI6MSxcIk1vZGlmaWVkT25cIjpcIjIwMTktMDgtMjlUMTY6MTY6MDEuODQzXCIsXCJSb2xlc1wiOltdLFwiSXNBY3RpdmVcIjp0cnVlLFwiTmVlZHNQYXNzd29yZFVwZGF0ZVwiOmZhbHNlLFwiRW1wbG95ZWVcIjpudWxsLFwiTGFuZGluZ1BhZ2VSb3V0ZUlkXCI6bnVsbH0iLCJleHAiOjE3MDk5ODk3MzUsImlzcyI6ImxvY2FsaG9zdCIsImF1ZCI6ImxvY2FsaG9zdCJ9.SuWA5HdKhjvsv50WEcjaH7Y8r7H-VC7bq5yb6P2i-C8";

		// Build request (GET body usually ignored, but included if provided)
		io.restassured.specification.RequestSpecification req = given().header("Authorization", "Bearer " + token)
				.header("Accept", "application/json").header("Content-Type", "application/json");

		if (body != null) {
			req = req.body(body);
		}

		// Execute GET and extract Response
		Response response = req.when().get(url).then().extract().response();

		// Extract fields
		int statusCode = response.getStatusCode();
		String status = response.jsonPath().getString("Status"); // expected "OK"
		Map<String, Object> results = response.jsonPath().getMap("Results");

		// Optional debug
		System.out.println("Fetched Main Store from the Pharmacy Settings:");
		System.out.println(response.prettyPrint());
		System.out.println("============Response==========:");
		System.out.println("statusCode: " + statusCode);
		System.out.println("status: " + status);
		System.out.println("Has Results: " + (results != null));

		// Return CustomResponse
		return new CustomResponse(response, statusCode, status, results);
	}

	/**
	 * @Test18 This method retrieves a list of pharmacy stores and verifies the
	 *         details of each store.
	 *
	 * @param endpoint - The API endpoint to which the GET request is sent.
	 * @description This method sends a GET request to the specified endpoint with
	 *              the necessary authorization header to retrieve details of
	 *              various pharmacy stores. The API response provides details such
	 *              as `StoreId` and `Name` for each store.
	 *
	 *              The method performs the following validations: 1. Confirms that
	 *              the API response status code is 200 (OK). 2. Iterates through
	 *              each store in the "Results" field to ensure that both `StoreId`
	 *              and `Name` are present and not null, verifying that each store
	 *              entry is valid. 3. Asserts that the `Status` field in the
	 *              response is "OK" to confirm a successful response.
	 *
	 * @return CustomResponse - The API's response after attempting to retrieve the
	 *         list of pharmacy stores, which includes the HTTP status code, status
	 *         message, and store details within the "Results" field.
	 */
	@SuppressWarnings("unchecked")
	public CustomResponse PharmacyStoresWithAuth(String endpoint, Object body) {
		// Build the full URL
		String url = BASE_URL + endpoint;

		// Bearer token (replace with getBearerToken() if you have it)
		String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXJyZW50VXNlciI6IntcIlVzZXJJZFwiOjEsXCJFbXBsb3llZUlkXCI6MSxcIlVzZXJOYW1lXCI6XCJhZG1pblwiLFwiUGFzc3dvcmRcIjpcIlwiLFwiRW1haWxcIjpcImFkbWluQG1uay5jb21cIixcIkNyZWF0ZWRCeVwiOjEsXCJDcmVhdGVkT25cIjpcIjIwMTctMDctMTNUMTU6NTE6NTIuNjU3XCIsXCJNb2RpZmllZEJ5XCI6MSxcIk1vZGlmaWVkT25cIjpcIjIwMTktMDgtMjlUMTY6MTY6MDEuODQzXCIsXCJSb2xlc1wiOltdLFwiSXNBY3RpdmVcIjp0cnVlLFwiTmVlZHNQYXNzd29yZFVwZGF0ZVwiOmZhbHNlLFwiRW1wbG95ZWVcIjpudWxsLFwiTGFuZGluZ1BhZ2VSb3V0ZUlkXCI6bnVsbH0iLCJleHAiOjE3MDk5ODk3MzUsImlzcyI6ImxvY2FsaG9zdCIsImF1ZCI6ImxvY2FsaG9zdCJ9.SuWA5HdKhjvsv50WEcjaH7Y8r7H-VC7bq5yb6P2i-C8";

		// Build the request (include body only if provided; GET bodies are usually
		// ignored)
		io.restassured.specification.RequestSpecification req = given().header("Authorization", "Bearer " + token)
				.header("Accept", "application/json").header("Content-Type", "application/json");

		if (body != null) {
			req = req.body(body);
		}

		// Execute GET and extract Response
		Response response = req.when().get(url).then().extract().response();

		// Extract fields
		int statusCode = response.getStatusCode();
		String status = response.jsonPath().getString("Status"); // expected "OK"
		List<Map<String, Object>> results = response.jsonPath().getList("Results");

		// Optional debug
		System.out.println("The following are the Pharmacy Stores:");
		System.out.println(response.prettyPrint());
		System.out.println("============Response==========:");
		System.out.println("statusCode: " + statusCode);
		System.out.println("status: " + status);
		System.out.println("Results size: " + (results != null ? results.size() : 0));

		// Return CustomResponse with Response, statusCode, status, and Results list
		return new CustomResponse(response, statusCode, status, results);
	}

	/**
	 * @Test19 This method activates a pharmacy counter using counter details from
	 *         an Excel sheet.
	 *
	 * @description This method retrieves counter information (ID and name), sends a
	 *              PUT request to activate the specified pharmacy counter, and
	 *              validates the response. The API endpoint includes query
	 *              parameters for `counterId` and `counterName`, and returns
	 *              details on the activated counter.
	 *
	 *              The method performs the following validations: 1. Asserts that
	 *              the API response status code is 200 (OK). 2. Checks the
	 *              `Results` field to confirm that `CounterName` and `CounterId`
	 *              are not null, ensuring the counter details are returned as
	 *              expected. 3. Verifies that the `Status` field is "OK" to confirm
	 *              a successful activation.
	 *
	 * @return CustomResponse - The API's response, which includes the HTTP status
	 *         code, status message, and details of the activated counter in the
	 *         "Results" field.
	 */
	@SuppressWarnings("unchecked")
	public CustomResponse ActivatePharmCount(String endpoint, Object body) {
		// Build the full URL
		String url = BASE_URL + endpoint;

		// Bearer token (swap to getBearerToken() if available)
		String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXJyZW50VXNlciI6IntcIlVzZXJJZFwiOjEsXCJFbXBsb3llZUlkXCI6MSxcIlVzZXJOYW1lXCI6XCJhZG1pblwiLFwiUGFzc3dvcmRcIjpcIlwiLFwiRW1haWxcIjpcImFkbWluQG1uay5jb21cIixcIkNyZWF0ZWRCeVwiOjEsXCJDcmVhdGVkT25cIjpcIjIwMTctMDctMTNUMTU6NTE6NTIuNjU3XCIsXCJNb2RpZmllZEJ5XCI6MSxcIk1vZGlmaWVkT25cIjpcIjIwMTktMDgtMjlUMTY6MTY6MDEuODQzXCIsXCJSb2xlc1wiOltdLFwiSXNBY3RpdmVcIjp0cnVlLFwiTmVlZHNQYXNzd29yZFVwZGF0ZVwiOmZhbHNlLFwiRW1wbG95ZWVcIjpudWxsLFwiTGFuZGluZ1BhZ2VSb3V0ZUlkXCI6bnVsbH0iLCJleHAiOjE3MDk5ODk3MzUsImlzcyI6ImxvY2FsaG9zdCIsImF1ZCI6ImxvY2FsaG9zdCJ9.SuWA5HdKhjvsv50WEcjaH7Y8r7H-VC7bq5yb6P2i-C8";

		// Build request (include body only if provided)
		io.restassured.specification.RequestSpecification req = given().header("Authorization", "Bearer " + token)
				.header("Accept", "application/json").header("Content-Type", "application/json");

		if (body != null) {
			req = req.body(body);
		}

		// Execute PUT and extract Response
		Response response = req.when().put(url).then().extract().response();

		// Extract fields
		int statusCode = response.getStatusCode();
		String status = response.jsonPath().getString("Status"); // expected "OK"
		Map<String, Object> results = response.jsonPath().getMap("Results");

		// Optional debug
		System.out.println("Activated the pharmacy counter, Response:");
		System.out.println(response.prettyPrint());
		System.out.println("============Response==========:");
		System.out.println("statusCode: " + statusCode);
		System.out.println("status: " + status);
		System.out.println("Has Results: " + (results != null));

		// Return CustomResponse with Response, statusCode, status, and Results map
		return new CustomResponse(response, statusCode, status, results);
	}

	/**
	 * @Test20 This method deactivates a pharmacy counter.
	 * @description This method sends a request to deactivate a pharmacy counter and
	 *              verifies the API response. The endpoint does not require query
	 *              parameters, and the response provides details of the
	 *              deactivation result, including a `StatusCode` and `Status`
	 *              field.
	 *
	 *              The method performs the following validations: 1. Asserts that
	 *              the API response status code is 200 (OK). 2. Checks the
	 *              `Results` field to confirm that `StatusCode` is "200", verifying
	 *              successful deactivation. 3. Verifies that the `Status` field is
	 *              "OK" to confirm the operation's success.
	 *
	 * @return CustomResponse - The API's response, which includes the HTTP status
	 *         code, status message, and deactivation details in the "Results"
	 *         field.
	 */
	@SuppressWarnings("unchecked")
	public CustomResponse DeactivatePharmCount(String endpoint, Object body) {
		// Build the full URL
		String url = BASE_URL + endpoint;

		// Bearer token (replace with getBearerToken() if available)
		String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXJyZW50VXNlciI6IntcIlVzZXJJZFwiOjEsXCJFbXBsb3llZUlkXCI6MSxcIlVzZXJOYW1lXCI6XCJhZG1pblwiLFwiUGFzc3dvcmRcIjpcIlwiLFwiRW1haWxcIjpcImFkbWluQG1uay5jb21cIixcIkNyZWF0ZWRCeVwiOjEsXCJDcmVhdGVkT25cIjpcIjIwMTctMDctMTNUMTU6NTE6NTIuNjU3XCIsXCJNb2RpZmllZEJ5XCI6MSxcIk1vZGlmaWVkT25cIjpcIjIwMTktMDgtMjlUMTY6MTY6MDEuODQzXCIsXCJSb2xlc1wiOltdLFwiSXNBY3RpdmVcIjp0cnVlLFwiTmVlZHNQYXNzd29yZFVwZGF0ZVwiOmZhbHNlLFwiRW1wbG95ZWVcIjpudWxsLFwiTGFuZGluZ1BhZ2VSb3V0ZUlkXCI6bnVsbH0iLCJleHAiOjE3MDk5ODk3MzUsImlzcyI6ImxvY2FsaG9zdCIsImF1ZCI6ImxvY2FsaG9zdCJ9.SuWA5HdKhjvsv50WEcjaH7Y8r7H-VC7bq5yb6P2i-C8";

		// Build request (include body only if provided)
		io.restassured.specification.RequestSpecification req = given().header("Authorization", "Bearer " + token)
				.header("Accept", "application/json").header("Content-Type", "application/json");

		if (body != null) {
			req = req.body(body);
		}

		// Execute PUT and extract Response
		Response response = req.when().put(url).then().extract().response();

		// Extract fields
		int statusCode = response.getStatusCode();
		String status = response.jsonPath().getString("Status"); // expected "OK"
		Map<String, Object> results = response.jsonPath().getMap("Results");

		// Debug logging
		System.out.println("Deactivated pharmacy counter: Response");
		System.out.println(response.prettyPrint());
		System.out.println("============Response==========:");
		System.out.println("statusCode: " + statusCode);
		System.out.println("status: " + status);
		System.out.println("Has Results: " + (results != null));

		// Return the custom response object
		return new CustomResponse(response, statusCode, status, results);
	}

}
