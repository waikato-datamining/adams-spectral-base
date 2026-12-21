/*
 *   This program is free software: you can redistribute it and/or modify
 *   it under the terms of the GNU General Public License as published by
 *   the Free Software Foundation, either version 3 of the License, or
 *   (at your option) any later version.
 *
 *   This program is distributed in the hope that it will be useful,
 *   but WITHOUT ANY WARRANTY; without even the implied warranty of
 *   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *   GNU General Public License for more details.
 *
 *   You should have received a copy of the GNU General Public License
 *   along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

/*
 * TableModel.java
 * Copyright (C) 2019-2026 University of Waikato, Hamilton, NZ
 */

package adams.gui.tools.idprovider;

import adams.gui.core.CheckableTableModel;
import adams.gui.selection.SelectSpectrumPanel;

import java.util.ArrayList;
import java.util.List;

/**
 * Table model for displaying the database IDs, IDs, formats and selected
 * state of spectra.
 *
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public class TableModel
  extends CheckableTableModel<SelectSpectrumPanel.TableModel> {

  /** for serialization. */
  private static final long serialVersionUID = 2776199413402687115L;

  /** whether to append the format. */
  protected boolean m_AppendFormat;

  /** the separator to use when appending the format. */
  protected String m_FormatSeparator;

  /**
   * default constructor.
   *
   * @param checkColumnHeader   header to use for the check column
   */
  public TableModel(String checkColumnHeader) {
    this(new SelectSpectrumPanel.TableModel(), checkColumnHeader);
  }

  /**
   * the constructor.
   *
   * @param model		model to display
   * @param checkColumnHeader   header to use for the check column
   */
  public TableModel(SelectSpectrumPanel.TableModel model, String checkColumnHeader) {
    super(model, checkColumnHeader);

    m_AppendFormat    = false;
    m_FormatSeparator = "|";
  }

  /**
   * Sets whether to append the format.
   *
   * @param value	true if to append
   */
  public void setAppendFormat(boolean value) {
    m_AppendFormat = value;
  }

  /**
   * Returns whether to append the format.
   *
   * @return		true if to append
   */
  public boolean getAppendFormat() {
    return m_AppendFormat;
  }

  /**
   * Sets the separator to use when appending the format.
   *
   * @param value	the separator
   */
  public void setFormatSeparator(String value) {
    m_FormatSeparator = value;
  }

  /**
   * Returns the separator in use when appending the format.
   *
   * @return		the separator
   */
  public String getFormatSeparator() {
    return m_FormatSeparator;
  }

  /**
   * Returns the selected items (sample IDs).
   *
   * @return		the selected items
   */
  public String[] getSelectedSampleIDs() {
    List<String> 	result;
    int			i;
    String		id;

    result = new ArrayList<>();

    for (i = 0; i < getRowCount(); i++) {
      if (getCheckedAt(i)) {
	id = "" + getModel().getValueAt(i, 1);
	if (m_AppendFormat)
	  id += m_FormatSeparator + getModel().getValueAt(i, 2);
	result.add(id);
      }
    }

    return result.toArray(new String[0]);
  }

  /**
   * Returns the sample ID at the specified location.
   *
   * @param row		the (actual, not visible) position of the spectrum
   * @return		the sample ID, null if failed to retrieve
   */
  public String getSampleIdAt(int row) {
    if ((row >= 0) && (row < getRowCount()))
      return "" + getModel().getValueAt(row, 1);
    else
      return null;
  }

  /**
   * Returns the format at the specified location.
   *
   * @param row		the (actual, not visible) position of the spectrum
   * @return		the format, null if failed to retrieve
   */
  public String getFormatAt(int row) {
    if ((row >= 0) && (row < getRowCount()))
      return "" + getModel().getValueAt(row, 2);
    else
      return null;
  }
}
