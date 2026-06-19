package com.example.test4;

import java.util.Properties;

public class Language {
	
private Properties countryAndLangus;

@Override
public String toString() {
	return "Language [countryAndLangus=" + countryAndLangus + "]";
}

public Properties getCountryAndLangus() {
	return countryAndLangus;
}

public void setCountryAndLangus(Properties countryAndLangus) {
	this.countryAndLangus = countryAndLangus;
}
}
