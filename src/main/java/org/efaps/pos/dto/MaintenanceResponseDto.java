/*
 * Copyright © 2003 - 2024 The eFaps Team (-)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.efaps.pos.dto;

import java.util.Collections;
import java.util.List;

import javax.annotation.processing.Generated;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(builder = MaintenanceResponseDto.Builder.class)
public class MaintenanceResponseDto
{

    private final List<MaintenanceInstruction> instructions;

    @Generated("SparkTools")
    private MaintenanceResponseDto(Builder builder)
    {
        this.instructions = builder.instructions;
    }

    public List<MaintenanceInstruction> getInstructions()
    {
        return instructions;
    }

    @Override
    public String toString()
    {
        return new StringBuilder()
                        .append(super.toString())
                        .append(", instructions=").append(instructions)
                        .append("]").toString();
    }

    @Generated("SparkTools")
    public static Builder builder()
    {
        return new Builder();
    }

    @Generated("SparkTools")
    public static final class Builder
    {

        private List<MaintenanceInstruction> instructions = Collections.emptyList();

        private Builder()
        {
        }

        public Builder withInstructions(List<MaintenanceInstruction> instructions)
        {
            this.instructions = instructions;
            return this;
        }

        public MaintenanceResponseDto build()
        {
            return new MaintenanceResponseDto(this);
        }
    }
}
