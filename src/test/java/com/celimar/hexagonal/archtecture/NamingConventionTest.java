package com.celimar.hexagonal.archtecture;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;

@AnalyzeClasses(packages = "com.celimar.hexagonal")
public class NamingConventionTest {

    @ArchTest
    public static final ArchRule useCaseResideOnlyUsecasesPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*UseCase")
            .should()
            .resideInAPackage("..application.core.usecases")
            .as("UseCase classes must reside inside usecases package");

    @ArchTest
    public static final ArchRule consumerResideOnlyConsumerPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*Consumer")
            .should()
            .resideInAPackage("..adapters.in.consumer")
            .as("Consumer classes must reside inside consumer package");

    @ArchTest
    public static final ArchRule controllerResideOnlyControllerPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*Controller")
            .should()
            .resideInAPackage("..adapters.in.controller")
            .as("Controller classes must reside inside controller package");

    @ArchTest
    public static final ArchRule mapperResideOnlyMapperPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*Mapper")
            .should()
            .resideInAnyPackage("..adapters.in.consumer.mapper", "..adapters.in.controller.mapper", "..adapters.out.client.mapper", "..adapters.out.repository.mapper")
            .as("Mapper classes must reside inside mapper package inside controller, consumer, out.client, out.repository");


    @ArchTest
    public static final ArchRule repositoryResideOnlyRepositoryPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*Repository")
            .should()
            .resideInAPackage("..adapters.out.repository")
            .as("Repository classes must reside inside controller package");

    @ArchTest
    public static final ArchRule entityResideOnlyRepositoryPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*Entity")
            .should()
            .resideInAPackage("..adapters.out.repository.entity")
            .as("Entity classes must reside inside entity package");

    @ArchTest
    public static final ArchRule outputPortResideOnlyOutPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*OutputPort")
            .should()
            .resideInAPackage("..application.ports.out")
            .as("OutputPort classes must reside inside ports.out package");

    @ArchTest
    public static final ArchRule inputPortResideOnlyInPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*InputPort")
            .should()
            .resideInAPackage("..application.ports.in")
            .as("InputPort classes must reside inside ports.in package");

    @ArchTest
    public static final ArchRule configPortResideOnlyConfigPackage = ArchRuleDefinition.classes()
            .that()
            .haveNameMatching(".*Config")
            .should()
            .resideInAPackage("..config")
            .as("Config classes must reside inside config package");


    @ArchTest
    public static final ArchRule mustBeConsumerSuffix = ArchRuleDefinition.classes()
            .that()
            .resideInAPackage("..consumer")
            .should()
            .haveSimpleNameEndingWith("Consumer");
}
