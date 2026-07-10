/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package loanstorage.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link Loan}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Loan
 * @generated
 */
public class LoanWrapper
	extends BaseModelWrapper<Loan> implements Loan, ModelWrapper<Loan> {

	public LoanWrapper(Loan loan) {
		super(loan);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("LoanId", getLoanId());
		attributes.put("Loanername", getLoanername());
		attributes.put("phonenumber", getPhonenumber());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long LoanId = (Long)attributes.get("LoanId");

		if (LoanId != null) {
			setLoanId(LoanId);
		}

		String Loanername = (String)attributes.get("Loanername");

		if (Loanername != null) {
			setLoanername(Loanername);
		}

		Long phonenumber = (Long)attributes.get("phonenumber");

		if (phonenumber != null) {
			setPhonenumber(phonenumber);
		}
	}

	@Override
	public Loan cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the loanername of this loan.
	 *
	 * @return the loanername of this loan
	 */
	@Override
	public String getLoanername() {
		return model.getLoanername();
	}

	/**
	 * Returns the loan ID of this loan.
	 *
	 * @return the loan ID of this loan
	 */
	@Override
	public long getLoanId() {
		return model.getLoanId();
	}

	/**
	 * Returns the phonenumber of this loan.
	 *
	 * @return the phonenumber of this loan
	 */
	@Override
	public long getPhonenumber() {
		return model.getPhonenumber();
	}

	/**
	 * Returns the primary key of this loan.
	 *
	 * @return the primary key of this loan
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the uuid of this loan.
	 *
	 * @return the uuid of this loan
	 */
	@Override
	public String getUuid() {
		return model.getUuid();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the loanername of this loan.
	 *
	 * @param Loanername the loanername of this loan
	 */
	@Override
	public void setLoanername(String Loanername) {
		model.setLoanername(Loanername);
	}

	/**
	 * Sets the loan ID of this loan.
	 *
	 * @param LoanId the loan ID of this loan
	 */
	@Override
	public void setLoanId(long LoanId) {
		model.setLoanId(LoanId);
	}

	/**
	 * Sets the phonenumber of this loan.
	 *
	 * @param phonenumber the phonenumber of this loan
	 */
	@Override
	public void setPhonenumber(long phonenumber) {
		model.setPhonenumber(phonenumber);
	}

	/**
	 * Sets the primary key of this loan.
	 *
	 * @param primaryKey the primary key of this loan
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the uuid of this loan.
	 *
	 * @param uuid the uuid of this loan
	 */
	@Override
	public void setUuid(String uuid) {
		model.setUuid(uuid);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	protected LoanWrapper wrap(Loan loan) {
		return new LoanWrapper(loan);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-1234399103