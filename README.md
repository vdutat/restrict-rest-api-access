# restrict-rest-api-access
## About / Synopsis

This plugin demonstrates how to limit the REST API access to 2 custom **automation operations** for Nuxeo users member of a Nuxeo group.

By default the Nuxeo group the users need to be member of is group `restricted-worklow-api-group`. You can change the group with the following configuration variable (to put in `nuxeo.conf` file or a configuration template):
```
restricted-worklow-api-group=myGroup
```

It was generated with the following commands:
```
mkdir restrict-rest-api-access && cd $_
nuxeo b multi-module single-module
# Edit java class, deployment-fragment.xml
mvn clean package
nuxeo b package
mvn clean install
```

## Table of contents

> * [restrict-rest-api-access](#restrict-rest-api-access)
>   * [About / Synopsis](#about--synopsis)
>   * [Table of contents](#table-of-contents)
>   * [Installation](#installation)
>   * [Requirements](#requirements)
>   * [Build](#build)
>   * [License](#license)
>   * [About Hyland Nuxeo](#about-hyland-nuxeo)

## Requirements

Building requires the following software:

* git
* maven

## Build

```
git clone ...
cd restrict-rest-api-access

mvn clean install
```

## Installation

```
nuxeoctl mp-install restrict-rest-api-access/restrict-rest-api-access-package/target/restrict-rest-api-access-*.zip
```

## Support

**These features are not part of the Nuxeo Production platform, they are not supported**

These solutions are provided for inspiration and we encourage customers to use them as code samples and learning resources.

This is a moving project (no API maintenance, no deprecation process, etc.) If any of these solutions are found to be useful for the Nuxeo Platform in general, they will be integrated directly into platform, not maintained here.

## License

[Apache License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.html)

## About Hyland Nuxeo

Nuxeo Platform is an open source Content Services platform, written in Java. Data can be stored in both SQL & NoSQL databases.

The development of the Nuxeo Platform is mostly done by Nuxeo employees with an open development model.

The source code, documentation, roadmap, issue tracker, testing, benchmarks are all public.

Typically, Nuxeo users build different types of information management solutions for [document management](https://www.nuxeo.com/solutions/document-management/), [case management](https://www.nuxeo.com/solutions/case-management/), and [digital asset management](https://www.nuxeo.com/solutions/dam-digital-asset-management/), use cases. It uses schema-flexible metadata & content models that allows content to be repurposed to fulfill future use cases.

More information is available at [www.nuxeo.com](https://www.nuxeo.com).


