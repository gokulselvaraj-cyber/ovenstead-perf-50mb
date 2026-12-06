export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Token {
  id: string;
  dueDate: string;
  customerId: string;
  amount?: number;
  score: number;
  limitAmount: number;
  approvedBy?: string;
  reference: string;
  updatedAt: string;
  status?: string;
  effectiveDate: string;
  productCode: string;
  channel?: string;
  expiryDate: string;
  accountId: string;
  reasonCode?: string;
  attempts: number;
  riskBand: string;
  branchCode?: string;
  active: boolean;
  currency: string;
  ratePercent?: number;
  createdAt: string;
  note: string;
  term?: number;
  feeAmount: number;
  externalId: string;
  priority?: number;
  region: string;
}
