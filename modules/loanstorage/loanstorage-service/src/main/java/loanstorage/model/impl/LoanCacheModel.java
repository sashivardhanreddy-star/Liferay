/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package loanstorage.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import loanstorage.model.Loan;

/**
 * The cache model class for representing Loan in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class LoanCacheModel implements CacheModel<Loan>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof LoanCacheModel)) {
			return false;
		}

		LoanCacheModel loanCacheModel = (LoanCacheModel)object;

		if (LoanId == loanCacheModel.LoanId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, LoanId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(9);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", LoanId=");
		sb.append(LoanId);
		sb.append(", Loanername=");
		sb.append(Loanername);
		sb.append(", phonenumber=");
		sb.append(phonenumber);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public Loan toEntityModel() {
		LoanImpl loanImpl = new LoanImpl();

		if (uuid == null) {
			loanImpl.setUuid("");
		}
		else {
			loanImpl.setUuid(uuid);
		}

		loanImpl.setLoanId(LoanId);

		if (Loanername == null) {
			loanImpl.setLoanername("");
		}
		else {
			loanImpl.setLoanername(Loanername);
		}

		loanImpl.setPhonenumber(phonenumber);

		loanImpl.resetOriginalValues();

		return loanImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		LoanId = objectInput.readLong();
		Loanername = objectInput.readUTF();

		phonenumber = objectInput.readLong();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(LoanId);

		if (Loanername == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(Loanername);
		}

		objectOutput.writeLong(phonenumber);
	}

	public String uuid;
	public long LoanId;
	public String Loanername;
	public long phonenumber;

}
// LIFERAY-SERVICE-BUILDER-HASH:-1978203892