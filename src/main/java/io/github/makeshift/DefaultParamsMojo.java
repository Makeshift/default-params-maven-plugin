package ninja.makeshift;

import java.util.List;
import java.util.Properties;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.project.MavenProject;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.plugins.annotations.LifecyclePhase;

@Mojo(name = "set-default-properties", defaultPhase = LifecyclePhase.VALIDATE)
public class DefaultParamsMojo extends AbstractMojo
{
    
    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject project;
    
    @Parameter(property = "defaultParams")
    private List<DefaultParam> defaultParams;
    
    @Override
    public void execute() throws MojoExecutionException
    {
        Properties properties = project.getProperties();
        for (DefaultParam param : defaultParams)
        {
            String name = param.getName();
            String value = param.getValue();
            if (!properties.containsKey(name))
            {
                getLog().info("Setting default property: " + name + " = " + value);
                properties.setProperty(name, value);
            }
            else
            {
                getLog().info("Property already set: " + name + " = " + properties.getProperty(name));
            }
        }
    }
}
