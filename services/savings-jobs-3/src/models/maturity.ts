export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Maturity {
  id: string;
  dueDate: string;
  accountId: string;
  feeAmount?: number;
  externalId: string;
  riskBand: string;
  createdAt?: string;
  updatedAt: string;
  active: boolean;
  limitAmount?: number;
  score: number;
  priority: number;
  status?: string;
  reference: string;
  currency: string;
  attempts?: number;
  customerId: string;
  approvedBy: string;
  amount?: number;
  effectiveDate: string;
  region: string;
  branchCode?: string;
  productCode: string;
  note: string;
  term?: number;
  channel: string;
  expiryDate: string;
  reasonCode?: string;
  ratePercent: number;
}
