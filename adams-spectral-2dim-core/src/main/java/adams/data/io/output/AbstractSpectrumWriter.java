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
 * AbstractSpectrumWriter.java
 * Copyright (C) 2011-2026 University of Waikato, Hamilton, New Zealand
 */

package adams.data.io.output;

import adams.core.ClassLister;
import adams.core.Stoppable;
import adams.data.spectrum.Spectrum;

/**
 * Abstract ancestor for writers that write spectra to files in various
 * formats.
 *
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public abstract class AbstractSpectrumWriter
  extends AbstractDataContainerWriter<Spectrum>
  implements Stoppable {

  /** for serialization. */
  private static final long serialVersionUID = 7316606397547533438L;

  /** whether reading was stopped. */
  protected boolean m_Stopped;

  /**
   * Returns whether writing of multiple containers is supported.
   * 
   * @return 		true if multiple containers are supported
   */
  @Override
  public boolean canWriteMultiple() {
    return false;
  }

  /**
   * Returns the tip text for this property.
   *
   * @return tip text for this property suitable for displaying in the GUI or
   *         for listing the options.
   */
  @Override
  public String outputTipText() {
    String	s;

    if (canWriteMultiple())
      s = "spectra";
    else
      s = "spectrum";

    if (m_OutputIsFile)
      return "The file to write the " + s + " to.";
    else
      return "The directory to write the " + s + " to.";
  }

  /**
   * Stops the execution.
   */
  @Override
  public void stopExecution() {
    m_Stopped = true;
  }

  /**
   * Returns a list with classnames of writers.
   *
   * @return the writer classnames
   */
  public static String[] getWriters() {
    return ClassLister.getSingleton().getClassnames(AbstractSpectrumWriter.class);
  }
}
