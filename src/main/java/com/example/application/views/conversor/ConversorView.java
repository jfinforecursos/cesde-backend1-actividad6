package com.example.application.views.conversor;

import com.example.application.views.MainLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.vaadin.lineawesome.LineAwesomeIconUrl;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

@PageTitle("Conversor")
@Route(value = "", layout = MainLayout.class)
@Menu(order = 0, icon = LineAwesomeIconUrl.FILE)
public class ConversorView extends VerticalLayout {

    private final List<IConversor> conversores;
    private final ComboBox<IConversor> selector;
    private final com.vaadin.flow.component.textfield.NumberField valor;
    private final Span resultado;
    private final Button botonConvertir;
    private final DecimalFormat formato;

    public ConversorView() {
        this.conversores = new ArrayList<>(ConversoresPredefinidos.todos());
        this.formato = new DecimalFormat("#,##0.######");

        H2 titulo = new H2("Conversores");

        selector = new ComboBox<>("Conversor");
        selector.setItems(conversores);
        selector.setItemLabelGenerator(IConversor::etiqueta);

        valor = new com.vaadin.flow.component.textfield.NumberField("Valor");
        valor.setClearButtonVisible(true);
        valor.setStep(0.01);

        resultado = new Span();

        botonConvertir = new Button("Convertir", event -> convertir());

        selector.addValueChangeListener(event -> {
            IConversor c = event.getValue();
            if (c == null) {
                return;
            }
            valor.setLabel("Valor en " + c.unidadOrigen());
            resultado.setText("");
        });

        if (!conversores.isEmpty()) {
            selector.setValue(conversores.get(0));
        }

        add(titulo, selector, valor, botonConvertir, resultado);
    }

    private void convertir() {
        IConversor c = selector.getValue();
        Double v = valor.getValue();
        if (c == null) {
            Notification.show("Selecciona un conversor");
            return;
        }
        if (v == null) {
            Notification.show("Ingresa un valor");
            return;
        }
        double r = c.convertir(v);
        resultado.setText(formato.format(r) + " " + c.unidadDestino());
    }

}
