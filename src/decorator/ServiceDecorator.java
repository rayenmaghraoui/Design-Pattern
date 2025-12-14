package decorator;

/**
 * Décorateur abstrait pour les services
 */
public abstract class ServiceDecorator implements ServiceComponent {
    protected ServiceComponent wrappedService;

    public ServiceDecorator(ServiceComponent service) {
        this.wrappedService = service;
    }

    @Override
    public String getDescription() {
        return wrappedService.getDescription();
    }

    @Override
    public double getPrice() {
        return wrappedService.getPrice();
    }
}
