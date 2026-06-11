// 1. Interfaz que define la estrategia común para todos los algoritmos de cálculo
interface BillingStrategy {
    calculatePrice(basePrice: number): number;
}

// 2. Estrategia Concreta: Precio Regular (Sin descuentos aplicados)
class RegularCustomerStrategy implements BillingStrategy {
    calculatePrice(basePrice: number): number {
        return basePrice;
    }
}

// 3. Estrategia Concreta: Descuento para Estudiantes (Aplica un 20% de descuento)
class StudentDiscountStrategy implements BillingStrategy {
    calculatePrice(basePrice: number): number {
        const discount = 0.20;
        return basePrice * (1 - discount);
    }
}

// 4. Estrategia Concreta: Convenio Corporativo (Aplica un 35% de descuento fijo)
class CorporatePartnerStrategy implements BillingStrategy {
    calculatePrice(basePrice: number): number {
        const corporateDiscount = 0.35;
        return basePrice * (1 - corporateDiscount);
    }
}

// 5. Contexto: Clase que interactúa con la estrategia seleccionada
class MembershipInvoice {
    private strategy: BillingStrategy;
    private baseAmount: number;

    constructor(baseAmount: number, strategy: BillingStrategy) {
        this.baseAmount = baseAmount;
        this.strategy = strategy; 
    }

    // Permite cambiar la estrategia de cobro dinámicamente en tiempo de ejecución
    public setStrategy(strategy: BillingStrategy): void {
        this.strategy = strategy;
    }

    // Delega la responsabilidad del cálculo de negocio a la estrategia activa
    public generateTotal(): number {
        return this.strategy.calculatePrice(this.baseAmount);
    }
}

// === Demostración de uso ===
const baseMembershipPrice = 500; // Costo base de la membresía mensual $500 MXN

// Cliente saca una membresía normal
const invoice = new MembershipInvoice(baseMembershipPrice, new RegularCustomerStrategy());
console.log(`Total Cliente Regular: $${invoice.generateTotal()}`); // Output: $500

// El cliente presenta credencial de estudiante: se cambia la estrategia dinámicamente
invoice.setStrategy(new StudentDiscountStrategy());
console.log(`Total con Descuento Estudiante: $${invoice.generateTotal()}`); // Output: $400

// Se procesa un alta bajo convenio corporativo
invoice.setStrategy(new CorporatePartnerStrategy());
console.log(`Total con Convenio Corporativo: $${invoice.generateTotal()}`); // Output: $325