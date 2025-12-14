package decorator;

import models.Service;

/**
 * Décorateur ajoutant une option Express
 */
public class ExpressDecorator extends ServiceDecorator {

    public ExpressDecorator(ServiceComponent service) {
        super(service);
    }

    @Override
    public String getDescription() {
        return wrappedService.getDescription() + " + Service Express";
    }

    @Override
    public double getPrice() {
        return wrappedService.getPrice() + 15.0;
    }

    @Override
    public Service getService() {
        return wrappedService.getService();
    }
}
