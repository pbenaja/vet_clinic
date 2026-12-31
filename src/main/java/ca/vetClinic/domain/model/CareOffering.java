package ca.vetClinic.domain.model;

import ca.vetClinic.domain.enumerator.CareService;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class CareOffering {
	private UUID id;
	private String name;
	private String description;
	private BigDecimal price;
	private int duration;
	private CareService careService;

	public CareOffering(UUID id, String name, String description, BigDecimal price, int duration,
			CareService careService) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.duration = duration;
		this.careService = careService;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public CareService getCareService() {
		return careService;
	}

	public void setCareService(CareService careService) {
		this.careService = careService;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		return id != null && id.equals(((CareOffering) o).id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
}