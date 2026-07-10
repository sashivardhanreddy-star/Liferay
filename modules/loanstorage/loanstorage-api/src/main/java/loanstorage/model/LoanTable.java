/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package loanstorage.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

/**
 * The table class for the &quot;LOAN_Loan&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see Loan
 * @generated
 */
public class LoanTable extends BaseTable<LoanTable> {

	public static final LoanTable INSTANCE = new LoanTable();

	public final Column<LoanTable, String> uuid = createColumn(
		"uuid_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<LoanTable, Long> LoanId = createColumn(
		"LoanId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<LoanTable, String> Loanername = createColumn(
		"Loanername", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<LoanTable, Long> phonenumber = createColumn(
		"phonenumber", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);

	private LoanTable() {
		super("LOAN_Loan", LoanTable::new);
	}

}
// LIFERAY-SERVICE-BUILDER-HASH:-435048879