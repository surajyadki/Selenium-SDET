package com.orangehrm.obj_utilities;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	static List<WebElement> options;
	static WebElement option;
	// SelectOptions
	public static void selectDropDown(WebElement element, Object val) {
		if (val instanceof String) {
			try {
				Object_Utilities.HandlingDropDown(element).selectByValue((String) val);
			} catch (Exception e) {
				Object_Utilities.HandlingDropDown(element).selectByVisibleText((String) val);
			}
		} else if (val instanceof Integer) {
			Object_Utilities.HandlingDropDown(element).selectByIndex((int) val);
		}
	}

	// DeselectOptions
	public static void deSelect(WebElement element) {
		Object_Utilities.HandlingDropDown(element).deselectAll();
	}

	public static void deSelect(WebElement element, Object val) {
		if (val instanceof String) {
			try {
				Object_Utilities.HandlingDropDown(element).deselectByValue((String) val);
			} catch (Exception e) {
				Object_Utilities.HandlingDropDown(element).deselectByVisibleText((String) val);
			}
		} else if (val instanceof Integer) {
			Object_Utilities.HandlingDropDown(element).deselectByIndex((int) val);
		}
	}

	// fetchOptions
	public static void readOptions(WebElement element, String operation) {

		
		switch (operation.toLowerCase()) {
		case "getallselected":

			options = Object_Utilities.HandlingDropDown(element).getAllSelectedOptions();
			System.out.println("All Selected Option : ");
			for (WebElement o : options) {
				System.out.println(o.getText());
			}
			break;
		case "getfirstselected":
			System.out.print("First Selected Option : ");
			option=Object_Utilities.HandlingDropDown(element).getFirstSelectedOption();
			System.out.println(option.getText());
			break;
		case "getoptions":
			options = Object_Utilities.HandlingDropDown(element).getOptions();
			System.out.println("All Options : ");
//			for (WebElement o : options) {
//				System.out.println(o.getText());
//			}
			options.forEach(option -> {
				System.out.println(option.getText());
			});

			break;
		default:
			System.out.println("Invalid operation. Please use 'getAllSelected', 'getFirstSelected', or 'getOptions'.");
		}
	}
}
