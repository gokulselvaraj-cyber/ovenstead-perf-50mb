export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Policy {
  id: string;
  branchCode: string;
  term: number;
  effectiveDate?: string;
  externalId: string;
  productCode: string;
  priority?: number;
  expiryDate: string;
  ratePercent: number;
  attempts?: number;
  approvedBy: string;
  feeAmount: number;
  customerId?: string;
  riskBand: string;
  active: boolean;
  reference?: string;
  createdAt: string;
  accountId: string;
  dueDate?: string;
  updatedAt: string;
  region: string;
  amount?: number;
  limitAmount: number;
  score: number;
  channel?: string;
  status: string;
  currency: string;
  note?: string;
  reasonCode: string;
}
