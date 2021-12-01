/**
 * This Source Code Form is subject to the terms of the Mozilla Public License,
 * v. 2.0. If a copy of the MPL was not distributed with this file, You can
 * obtain one at http://mozilla.org/MPL/2.0/. OpenMRS is also distributed under
 * the terms of the Healthcare Disclaimer located at http://openmrs.org/license.
 *
 * Copyright (C) OpenMRS Inc. OpenMRS is a registered trademark and the OpenMRS
 * graphic logo is a trademark of OpenMRS Inc.
 */
package org.openmrs;

import org.openmrs.attribute.Attribute;
import org.openmrs.attribute.BaseAttribute;

import javax.persistence.Access;
import javax.persistence.AccessType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * A value for a user-defined {@link ProviderAttributeType} that is stored on a {@link Provider}.
 *
 * @see Attribute
 * @since 1.9
 */
@Entity
@Table(name = "provider_attribute")
public class ProviderAttribute extends BaseAttribute<ProviderAttributeType, Provider> implements Attribute<ProviderAttributeType, Provider> {

	@Id
	@Column(name = "provider_attribute_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer providerAttributeId;
	
	public Integer getProviderAttributeId() {
		return providerAttributeId;
	}
	
	public void setProviderAttributeId(Integer providerAttributeId) {
		this.providerAttributeId = providerAttributeId;
	}
	
	public Provider getProvider() {
		return getOwner();
	}
	
	public void setProvider(Provider provider) {
		setOwner(provider);
	}
	
	@Override
	public Integer getId() {
		return getProviderAttributeId();
	}
	
	@Override
	public void setId(Integer id) {
		setProviderAttributeId(id);
	}

	@Override
	@Access(AccessType.PROPERTY)
	@ManyToOne(optional = false)
	@JoinColumn(name = "provider_id")
	public Provider getOwner() {
		return super.getOwner();
	}

	@Override
	public void setOwner(Provider owner) {
		super.setOwner(owner);
	}

	@Override
	@Access(AccessType.PROPERTY)
	@ManyToOne(optional = false)
	@JoinColumn(name = "attribute_type_id")
	public ProviderAttributeType getAttributeType() {
		return super.getAttributeType();
	}

	@Override
	public void setAttributeType(ProviderAttributeType attributeType) {
		super.setAttributeType(attributeType);
	}
}
