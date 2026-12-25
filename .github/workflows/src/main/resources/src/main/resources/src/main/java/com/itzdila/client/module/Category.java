package com.itzdila.client.module;

public enum Category {
	PVP("PvP"),
	DONUT("Donut"),
	VISUALS("Visuals"),
	RENDER("Render"),
	MISC("Misc"),
	AC_OFF("AC Off");

	public final String label;

	Category(String label) {
		this.label = label;
	}
}
