<!--

    Sonatype Nexus (TM) Open Source Version
    Copyright (c) 2008-present Sonatype, Inc.
    All rights reserved. Includes the third-party code listed at http://links.sonatype.com/products/nexus/oss/attributions.

    This program and the accompanying materials are made available under the terms of the Eclipse Public License Version 1.0,
    which accompanies this distribution and is available at http://www.eclipse.org/legal/epl-v10.html.

    Sonatype Nexus (TM) Professional Version is available from Sonatype, Inc. "Sonatype" and "Sonatype Nexus" are trademarks
    of Sonatype, Inc. Apache Maven is a trademark of the Apache Software Foundation. M2eclipse is a trademark of the
    Eclipse Foundation. All other trademarks are the property of their respective owners.

-->


# Sonatype Nexus Repository Core

For years, Nexus Repository OSS Core has helped teams manage the components they rely on to build software. As the project evolves, the OSS Core codebase will no longer receive updates.

If you’re looking for a free version of Nexus Repository that continues to receive new functionality and security updates, [Nexus Repository Community Edition is available here](https://www.sonatype.com/products/nexus-community-edition-download). It gives teams a way to keep using Nexus Repository while Sonatype continues investing in a free edition.

The [nexus-public repository](https://github.com/sonatype/nexus-public/) will remain open for OSS Core users to share feedback. You can also tell Sonatype what you need through [the community feedback form](https://community.sonatype.com/c/nexus-repository/6). Your input will help Sonatype understand community needs and inform future decisions about an open-source version of Nexus Repository.

## Build Requirements

Builds use Apache Maven and require Java 21. Apache Maven wrapper scripts are included in the source tree.

## Building From Source

Released versions are tagged and branched using a name of the form `release-{version}`. For example: `release-3.89.0-09`

To build a tagged release, first fetch all tags:

```shell
git fetch --tags
```

Then checkout the remote branch you want. For example:

```shell
git checkout -b release-3.89.0-09 origin/release-3.89.0-09 --
```

### Initialize Yarn Workspaces

Before building with Maven, initialize the Yarn workspaces (required for frontend modules):

```shell
# Enable corepack (ships with Node.js 16.10+)
corepack enable

# Install workspace dependencies
corepack yarn install
```

### Build

Build using the included Maven wrapper script:

```shell
./mvnw clean install -Ppublic
```

## Running

To run Nexus Repository Core after building:

1. Navigate to `public/selfhosted/assemblies/nexus-repository-core/target/assembly`
2. Run `java -jar bin/nexus-repository-core-*.jar`

The application will create a sonatype-work directory at `public/selfhosted/assemblies/nexus-repository-core/target/sonatype-work`, 
which will contain the default administrator credentials, database, and file blobstore.

## License

This project is licensed under the Eclipse Public License - v 1.0, you can read the full text [here](LICENSE.txt)
