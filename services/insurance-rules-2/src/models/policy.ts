export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Policy {
  id: string;
  approvedBy: string;
  reasonCode: string;
  updatedAt?: string;
  dueDate: string;
  expiryDate: string;
  createdAt?: string;
  accountId: string;
  currency: string;
  priority?: number;
  customerId: string;
  channel: string;
  score?: number;
  effectiveDate: string;
  limitAmount: number;
  productCode?: string;
  branchCode: string;
  externalId: string;
  region?: string;
  riskBand: string;
  active: boolean;
  term?: number;
  status: string;
  feeAmount: number;
  note?: string;
  attempts: number;
  reference: string;
  amount?: number;
  ratePercent: number;
}
