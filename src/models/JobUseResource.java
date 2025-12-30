package models;

public class JobUseResource {
    private Job job;
    private Resource resource;
    private int count;

    public JobUseResource(Job job, Resource resource, int count) {
        this.job = job;
        this.resource = resource;
        this.count = count;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
