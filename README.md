# Paper cookbook

A git repository containing examples on using the Paper API inside your plugins.

## Project structure

Individual example plugins are contained inside the [`/examples`](/examples) folder. Their names are descriptive in
the aspect they are showcasing.

To get an overview of all project names (as expected by Gradle), you can run `./gradlew projects`.

To run an example plugin, use `./gradlew :project:runServer`. The project name can be found through
the above-mentioned command, however it is typically just the folder name.

For example, to run a test server for `event-listeners`, use this command:

```bash
./gradlew :event-listeners:runServer --console=plain
```

You can join that server using the latest Minecraft version and the IP `localhost`.

### Order

All examples are numbered. The order is defined based on knowledge required to understand the
example. Some examples may use aspects already explained in a previous example without
additional commentary (such as the use of events in later examples).

## Documentation

Most classes inside an individual subproject have Javadocs or in-code comments added onto them. You can
read those to get an easier overview over what the code does. Oftentimes, Paper documentation pages are
linked. It is hightly recommended you check these out.

## Contributing

If you want to add an example to the cookbook, please check out [CONTRIBUTING.md](CONTRIBUTING.md).

## License

This project is licensed under the terms of
the [GNU General Public License](https://www.gnu.org/licenses/gpl-3.0.en.html).
See [LICENSE.md](LICENSE.md) for more details.
