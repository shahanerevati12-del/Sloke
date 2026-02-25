package com.skillio.base;

public interface Locator {
	String titleOfPage = "h2[class=\"BpkText_bpk-text__ODI4Y BpkText_bpk-text--heading-2__OWExO BpkText_bpk-text--text-primary-inverse__NTgzN Homepage_headerStrapline__YjM1Z\"]";
	String dropDownOption = "div[class=\"ChipDropdown_PopoverTarget__MWMyN\"]";
	String dropDownOptionMenu = "ul[class=\"BpkList_bpk-list__ZjlmN ChipDropdown_list__NjljZ\"]>li";
	String oneWayOption = "li span[data-testid=\"ONE_WAY\"]";
	String returnOption = "li span[data-testid=\"RETURN\"]";
	String multiCityOption = "li span[data-testid=\"MULTI_DESTINATION\"]";
	String fromOption = "label#originInput-label";
	String fromButtonsearch = "input#originInput-input";
	String fromList="div[class=\"OriginSearchControlGroup_AutoSuggestContainer__YmJiO\"]>div:nth-child(2) ul#originInput-menu";
	String toButtonSearch="input#destinationInput-input";
	String toList="ul#destinationInput-menu";
	String dateSelect="button[data-testid=\"depart-btn\"]>span:nth-child(1)";
	String dateSelectChart="div[data-testid=\"DatePickerDesktop\"]";
	String specificDate="div[class=\"CustomCalendar_CalendarGroup__ZWNhY\"] h2";
	String nextMonth="div[class=\"CustomCalendar_header__NjY0M\"] button:nth-child(2)";
	String specificDateselect="div[data-testid=\"dateContainer\"] div button";
	String flexibleDateOption="button[id=\"1\"] span[class=\"CalendarTab_Chip__MmVkM\"]";
	String monthYearTexts="div[class=\\\"MonthSelector_MonthContent__NmQxN\\\"] div div button";
	String applyButton="button[class=\"BpkButton_bpk-button__NDRjO BpkButton_bpk-button--large__NTAzM BpkButton_bpk-button--featured__ODFhM DatePickerFooter_SearchButton__MWQ2M\"]";
    String travellerAndcabinButton="button[data-testid=\"traveller-button\"]";
    String adultOption="input[id=\"adult-nudger\"]";
    String adultDecreaseButton="button[title=\"Fewer Adults\"]";
    String adultIncrementButton="button[title=\"More Adults\"]";
    String childoption="input[id=\"children-nudger\"]";
	String childIncrementButton = "button[title=\"More Children\"]";
	String childDecreaseButton = "button[title=\"Fewer Children\"]";
	String childAgeDropdown="select[class=\"BpkSelect_bpk-select__NzU3O ChildAgeSelector_select__NmU3N\"]";
	String airportCheckbox="label[class=\"BpkCheckbox_bpk-checkbox__MTdiN BpkCheckbox_bpk-checkbox--white__Njg4O OriginSearchControlGroup_NearbyAirportsCheckbox__OGIxZ\"]";
    String fightCheckBox="input[aria-label=\"Direct flights\"]";
    String hotelCheckBox="input[aria-label=\"Add a hotel\"]";
    String labelCheckbox="div[class=\"SearchControls_grid__MGZmZ\"] label";
    String searchButton="button[data-testid=\"desktop-cta\"]";
}


