package decorator;

import models.Service;

/**
 * Décorateur ajoutant une option Premium
 */
public class PremiumDecorator extends ServiceDecorator {

    public PremiumDecorator(ServiceComponent service) {
        super(service);
    }

    @Override
    public String getDescription() {
        return wrappedService.getDescription() + " + Option Premium";
    }

    @Override
    public double getPrice() {
        return wrappedService.getPrice() + 20.0;
    }

    @Override
    public Service getService() {
        return wrappedService.getService();
    }
}
