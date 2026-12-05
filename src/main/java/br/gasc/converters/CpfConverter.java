package br.gasc.converters;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(value = "cpfConverter")
public class CpfConverter implements Converter<Object> {
	private final String REGEX_CPF = "(\\d{3})(\\d{3})(\\d{3})(\\d{2})";
		
	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		if(value == null || value.trim().isEmpty())
			return null;
		return value.replaceAll("\\D", "");
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		if(value == null)
			return "";
		
		String digitos = value.toString().replaceAll("\\D", "");
		
		if(digitos.length() != 11)
			return "";
		
		return digitos.replaceAll(REGEX_CPF, "$1.$2.$3-$4");
	}

}