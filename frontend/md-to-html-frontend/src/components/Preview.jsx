import React from "react";

export default function Preview({ html }) {
  return <div className="preview" dangerouslySetInnerHTML={{ __html: html }} />;
}
