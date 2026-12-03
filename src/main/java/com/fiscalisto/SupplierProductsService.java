// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.DeletedSupplierProduct;
import com.fiscalisto.model.ImportSupplierPricesParams;
import com.fiscalisto.model.ListSupplierProductsParams;
import com.fiscalisto.model.RemoveSupplierProductParams;
import com.fiscalisto.model.SaveSupplierProductParams;
import com.fiscalisto.model.SupplierPriceImport;
import com.fiscalisto.model.SupplierProduct;
import com.fiscalisto.model.SupplierProductList;

/**
 * Órdenes de compra: client.supplierProducts().
 */
public final class SupplierProductsService {
    private final ApiClient api;

    SupplierProductsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar productos de proveedores
     * <p>
     * Lo que vende un proveedor (supplier) o quién vende un producto (product), con su último precio, el anterior y sus condiciones: el catálogo de donde las órdenes de compra toman sus precios. Se aprende de sus órdenes y facturas, o se escribe con POST /v1/supplier_products. El preferido primero.
     * <p>
     * GET /v1/supplier_products
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-supplier-products
     */
    public SupplierProductList list(ListSupplierProductsParams params, RequestOptions options) {
        return api.request("GET", "/v1/supplier_products", null, params, false, SupplierProductList.class, options);
    }

    public SupplierProductList list(ListSupplierProductsParams params) {
        return list(params, null);
    }

    public SupplierProductList list() {
        return list(null, null);
    }

    /**
     * Guardar un producto de un proveedor
     * <p>
     * Pone un producto en el catálogo de un proveedor, o cambia lo que mande: su código, precio (el anterior queda en previous_price), mínimo, días de entrega, descuento, IEPS o si es el preferido (solo uno por producto).
     * <p>
     * POST /v1/supplier_products
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/save-supplier-product
     */
    public SupplierProduct save(SaveSupplierProductParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_products", params, null, true, SupplierProduct.class, options);
    }

    public SupplierProduct save(SaveSupplierProductParams params) {
        return save(params, null);
    }

    /**
     * Quitar un producto de un proveedor
     * <p>
     * Lo quita de su catálogo; sus órdenes y facturas lo conservan.
     * <p>
     * POST /v1/supplier_products/remove
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/remove-supplier-product
     */
    public DeletedSupplierProduct remove(RemoveSupplierProductParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_products/remove", params, null, true, DeletedSupplierProduct.class, options);
    }

    public DeletedSupplierProduct remove(RemoveSupplierProductParams params) {
        return remove(params, null);
    }

    /**
     * Importar la lista de precios de un proveedor
     * <p>
     * Como «Importar lista de precios» en su página: cada renglón se busca por su código del proveedor, su SKU o código de barras (code) o su descripción, y su precio queda en el catálogo. Lo que no se encuentra vuelve en unmatched, o se crea con create_products.
     * <p>
     * POST /v1/supplier_products/import
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/import-supplier-prices
     */
    public SupplierPriceImport importPrices(ImportSupplierPricesParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_products/import", params, null, true, SupplierPriceImport.class, options);
    }

    public SupplierPriceImport importPrices(ImportSupplierPricesParams params) {
        return importPrices(params, null);
    }
}
