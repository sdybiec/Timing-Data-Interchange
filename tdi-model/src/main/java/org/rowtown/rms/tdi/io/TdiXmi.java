package org.rowtown.rms.tdi.io;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.XMLResource;

/**
 * How TDI documents are written as XMI. Every Java writer of a TDI file saves with {@link #saveOptions()}, so the
 * files look the same whoever wrote them.
 *
 * <p>{@link XMLResource#OPTION_KEEP_DEFAULT_CONTENT} writes an attribute left at its default when the metamodel
 * spells that default out ({@code defaultValueLiteral}): a crossing's {@code captureStatus="expected"}, a sprint
 * winner's split interval {@code time="0"}, a start's lane {@code id="0"}, and the others TDI's model lists. A reader
 * then sees the value in the file instead of having to know EMF's default. {@code TimingRace.timingMethod} has no
 * default: it is unsettable and required, and stays out of the file when it was not set, which makes the document
 * invalid (see {@code TdiValidation}).
 *
 * <p>This is about files only. Vellum's wire form carries what is set ({@code eIsSet}), whatever these options say.
 */
public final class TdiXmi {

	private TdiXmi() {
	}

	/** A new, modifiable map of the options every TDI file is saved with. */
	public static Map<Object, Object> saveOptions() {
		Map<Object, Object> options = new HashMap<>();
		options.put(XMLResource.OPTION_KEEP_DEFAULT_CONTENT, Boolean.TRUE);
		options.put(XMLResource.OPTION_ENCODING, "UTF-8");
		return options;
	}

	/** Saves {@code resource} to its URI with {@link #saveOptions()}. */
	public static void save(Resource resource) throws IOException {
		resource.save(saveOptions());
	}

	/** Saves {@code resource} to {@code out} with {@link #saveOptions()}. */
	public static void save(Resource resource, OutputStream out) throws IOException {
		resource.save(out, saveOptions());
	}
}
