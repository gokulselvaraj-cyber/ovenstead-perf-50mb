export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Token {
  id: string;
  createdAt: string;
  accountId: string;
  expiryDate?: string;
  riskBand: string;
  branchCode: string;
  priority?: number;
  region: string;
  updatedAt: string;
  attempts?: number;
  customerId: string;
  productCode: string;
  approvedBy?: string;
  feeAmount: number;
  reasonCode: string;
  channel?: string;
  term: number;
  dueDate: string;
  amount?: number;
  active: boolean;
  externalId: string;
  note?: string;
  status: string;
  limitAmount: number;
  currency?: string;
  effectiveDate: string;
  reference: string;
  ratePercent?: number;
  score: number;
}
