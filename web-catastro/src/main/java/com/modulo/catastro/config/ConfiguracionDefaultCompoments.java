package com.modulo.catastro.config;

import jakarta.faces.application.Application;
import jakarta.faces.application.ApplicationWrapper;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import org.primefaces.component.api.UICalendar;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.commandlink.CommandLink;
import org.primefaces.component.datatable.DataTable;
import org.primefaces.component.datepicker.DatePicker;
import org.primefaces.component.dialog.Dialog;
import org.primefaces.component.inputnumber.InputNumber;
import org.primefaces.component.panelgrid.PanelGrid;
import org.primefaces.component.selectonemenu.SelectOneMenu;

/**
 * Permite la configracion por defecto de cada componente
 */
public class ConfiguracionDefaultCompoments extends ApplicationWrapper {

    public ConfiguracionDefaultCompoments(Application wrapped) {
        super(wrapped);
    }

    @Override
    public UIComponent createComponent(FacesContext context, String componentType, String rendererType) {
        UIComponent component = super.createComponent(context, componentType, rendererType);
        if (component instanceof UICalendar calendar) {
            calendar.setPattern("yyyy-MM-dd");
            if (component instanceof DatePicker) {
                DatePicker calendar2 = (DatePicker) component;
                calendar2.setYearRange("c-100:c+100");
                calendar2.setYearNavigator(true);
                calendar2.setMonthNavigator(true);
                calendar2.setSelectOtherMonths(true);
                calendar2.setLocale("es");
                calendar2.setFlex(true);
            } else {
                Calendar calendar2 = (Calendar) component;
                calendar2.setYearRange("c-100:c+100");
                calendar2.setNavigator(true);
                calendar2.setSelectOtherMonths(true);
                calendar2.setShowOtherMonths(true);
                calendar2.setShowButtonPanel(true);
                calendar2.setLocale("es");
            }
        }

        if (component instanceof InputNumber inputNumber) {
            inputNumber.setModifyValueOnWheel(false);
            inputNumber.setDecimalSeparator(".");
            inputNumber.setThousandSeparator("");
        }

        if (component instanceof Dialog dialog) {
            dialog.setCloseOnEscape(true);
            dialog.setModal(true);
            dialog.setResponsive(true);
            dialog.setWidth("65%");
        }

        if (component instanceof CommandButton commandButton) {
            commandButton.setIconPos("fa fa-refresh");
            commandButton.setDisableOnAjax(true);
            commandButton.setIgnoreComponentNotFound(true);
            commandButton.setPartialSubmit(false);
            commandButton.setStyle("padding-left: 1px; padding-rigth: 1px;");
        }

        if (component instanceof CommandLink commandLink) {
            commandLink.setIgnoreComponentNotFound(true);
            commandLink.setPartialSubmit(false);
            if (commandLink.getProcess() == null) {
                commandLink.setProcess("@this");
            }
        }

        if (component instanceof PanelGrid panelGrid) {
            //            panelGrid.setStyleClass("ui-panelgrid-blank");
        }
        if (component instanceof DataTable table) {
            table.setFilterEvent("enter");
            table.setCurrentPageReportTemplate("Mostrando {startRecord}-{endRecord} de {totalRecords}");
            table.setPaginatorAlwaysVisible(false);
            table.setPaginator(true);
            table.setRows(50);
            table.setLazy(false);
            table.setPaginatorPosition("bottom");
            table.setPaginatorTemplate("{FirstPageLink} {PreviousPageLink} {PageLinks} {CurrentPageReport} {NextPageLink} {LastPageLink} {RowsPerPageDropdown}");
        }
        if (component instanceof SelectOneMenu oneMenu) {
            oneMenu.setDynamic(true);
            oneMenu.setFilter(true);
            oneMenu.setFilterMatchMode("contains");
            oneMenu.setAppendTo("@(body)");

        }

        return component;
    }

}
