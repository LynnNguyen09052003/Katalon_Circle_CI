package com.pttkpm.warehouse

import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

class WarehouseScenarios {
    static final String SUPPLIER = 'Apple Việt Nam'
    static final String CUSTOMER = 'Nguyễn Văn A'
    static final String VARIANT = 'IP14PM-8-256-BLACK - iPhone 14 Pro Max'
    static final String OTHER_VARIANT = 'SGS23U-12-256-BLACK - Samsung Galaxy S23 Ultra'

    static void importForm(String code, String imeis, String cost = '15000000',
                           String supplier = SUPPLIER, String variant = VARIANT, String notes = '') {
        UI.fill(['import-code': code, 'import-notes': notes])
        if (supplier) {
            UI.select('import-supplier', supplier)
        }
        importLine(0, imeis, cost, variant)
    }

    static void importLine(int index, String imeis, String cost, String variant) {
        if (variant) {
            UI.select("import-variant-${index}", variant)
        }
        UI.fill([("import-unit-cost-${index}".toString()): cost, ("import-imeis-${index}".toString()): imeis])
    }

    static List<String> stock(int count) {
        List<String> imeis = Data.generateIMEIList(count).split('\n').toList()
        AuthKeywords.navigateTo('/imports')
        String code = Data.generateRandomCode('PO')
        importForm(code, imeis.join('\n'))
        UI.submit('import-code')
        UI.saved(code, count.toString())
        return imeis
    }

    static void exportForm(String code, String imeis, String customer = CUSTOMER, String notes = '',
                           String variant = VARIANT) {
        UI.fill(['export-code': code, 'export-unit-price-0': '20000000', 'export-imeis-0': imeis, 'export-notes': notes])
        UI.select('export-variant-0', variant)
        if (customer) {
            UI.select('export-customer', customer)
        }
    }

    static String soldDevice() {
        String imei = stock(1).first()
        AuthKeywords.navigateTo('/exports')
        String code = Data.generateRandomCode('SO')
        exportForm(code, imei)
        UI.submit('export-code')
        UI.saved(code, CUSTOMER, '1')
        return imei
    }

    static void ticketForm(String code, String imei, String type, String issue) {
        UI.fill(['service-code': code, 'service-issue': issue])
        if (imei) {
            UI.select('service-imei', imei)
        }
        UI.select('service-ticket-type', type)
    }

    static void inventoryStatus(String imei, String status) {
        AuthKeywords.navigateTo('/products')
        UI.fill(['inventory-search': imei])
        UI.rowHas(imei, status)
    }
}
