# Skeleton Replay PyCharm Plugin

Embedded PyCharm workbench for [Skeleton](https://github.com/ml-affairs/skeleton).

The plugin is a JetBrains frontend over the `skeleton-replay` Python package. It
does not trace Python code itself. It uses the project's configured Python
interpreter, invokes the installed `skeleton` CLI, reads `session.json`, and
renders the linked artifacts inside PyCharm.

![How the PyCharm plugin uses the Python engine and session manifest](docs/product/engine-contract.svg)

## Getting Started

1. Install [Skeleton Replay from JetBrains Marketplace](https://plugins.jetbrains.com/plugin/32807-skeleton-replay).
2. Install the `skeleton-replay` Python package in your project environment:

   ```bash
   python -m pip install skeleton-replay
   python -m skeleton_replay --help
   ```

   Use the same interpreter that PyCharm uses for the project.
3. Open a Python project in PyCharm.
4. Open the Skeleton tool window. It automatically scans the project for
   existing Skeleton reports under `tests/**/.skeleton/**/session.json` and the
   project-root `.skeleton` directory.
5. Run `Replay with Skeleton` from a Python file, or load an existing
   `session.json` or `report.html` artifact.
6. Use `Follow in IDE` to synchronize report timeline selections with the
   editor and Project view.

## First Workbench

- Tool Window with Report, Workflow, Artifacts, Quality, and Log tabs.
- Startup discovery for existing Skeleton reports, with clickable report choices,
  project-relative labels, a manual rescan button, an unload action, and
  first-run PyPI/LLM-CLI scenario-test guidance.
- Project settings for interpreter command, output directory, include/exclude
  filters, max events, and package installation command.
- Run actions for Python scripts and pytest targets.
- Follow in IDE sync from the report timeline to PyCharm source, Project view,
  and function/line highlighting.
- Marketplace-ready Gradle setup with signing and beta publishing hooks.

## Product Surface

<table>
  <tr>
    <td width="50%" valign="top">
      <img src="docs/product/replay.svg" alt="" width="40"><br>
      <strong>Embedded replay</strong><br>
      Load <code>report.html</code> inside PyCharm and step through the Skeleton timeline without leaving the IDE.
    </td>
    <td width="50%" valign="top">
      <img src="docs/product/architecture-graph.svg" alt="" width="40"><br>
      <strong>Follow in IDE</strong><br>
      Keep the Project view, editor, and active function highlight aligned with the selected runtime event.
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <img src="docs/product/workflow.svg" alt="" width="40"><br>
      <strong>Workflow evidence</strong><br>
      Read the generated <code>workflow.md</code> beside the report, artifacts, quality summary, and run log.
    </td>
    <td width="50%" valign="top">
      <img src="docs/product/trace.svg" alt="" width="40"><br>
      <strong>Script and pytest replay</strong><br>
      Run Skeleton against Python files or pytest targets using the project interpreter configured in PyCharm.
    </td>
  </tr>
</table>

## Local Development

```bash
gradle runIde
gradle test
gradle buildPlugin
gradle verifyPlugin
```

Marketplace publishing uses environment variables:

```text
CERTIFICATE_CHAIN
PRIVATE_KEY
PRIVATE_KEY_PASSWORD
PUBLISH_TOKEN
```

## Marketplace

- Documentation: https://github.com/ml-affairs/skeleton-replay-plugin#readme
- Bug tracker: https://github.com/ml-affairs/skeleton-replay-plugin/issues
- Privacy policy: https://github.com/ml-affairs/skeleton-replay-plugin/blob/main/PRIVACY.md

## Engine Contract

The Python engine writes `session.json` beside each artifact set. The plugin
should treat it as the primary integration contract and avoid parsing CLI output
for artifact discovery.

## Troubleshooting

| Symptom | Check |
| --- | --- |
| Engine command is unavailable | Run `python -m skeleton_replay --help` with the project's configured interpreter. Installing into another environment does not install it for this project. |
| A fresh run is missing from the tool window | Rescan reports, or load its `session.json` directly. Check the configured output directory. |
| Report opens but source navigation is incomplete | Keep the generated artifact set together and open the project whose source paths the trace records. |

To isolate an engine problem from an IDE problem, generate an artifact set from
the project terminal:

```bash
python -m skeleton_replay run --no-open path/to/script.py
```

Replace the path with an existing script, then load the generated `session.json`
in the tool window. Traces describe the observed run; they do not prove that
unexecuted code paths work.
